package com.wmai.cache;

public class ArrayCache {
    // Variables
    private CacheEntry[] entries;
    private int numEntries;
    private int numHits;
    private int numMisses;

    // Default Constructor
    public ArrayCache(){
        this(10);
    }

    // Overloaded Constructor
    public ArrayCache(int sz){
        entries = new CacheEntry[sz];
        this.numEntries = 0;
        this.numHits = 0;
        this.numMisses = 0;
    }

    // Put takes a name and a value, and adds it to the cache
    public void put(String name, String value){
        // If array is full, shift from entries.length - 1
        if(numEntries == entries.length){
            shiftEntries(entries.length - 1);
            entries[0] = new CacheEntry(name,value);
        }
        else{
            // Shift all cells in the array one cell to the right up to number of entries
            shiftEntries(numEntries);
            // Put the new entry at index 0
            entries[0] = new CacheEntry(name,value);
            }

        // If the number of entries is less than entries.length, increment numEntries
        if(numEntries < entries.length){
            numEntries++;
        }
    }

    // Get takes a name and searches entries for a CacheEntry with the given name
    public String get(String name){
        // If array is empty, numMisses++, and return null
        if(isEmpty()){
            numMisses++;
            return null;
        }
        // Searches entries for a CacheEntry with the given name
        for(int i = 0; i < numEntries; i++){
            // If found at index idx, the CacheEntry should be saved, all entries less than idx moved right
            if(entries[i].getName().equalsIgnoreCase(name)){
                CacheEntry savedEntry = new CacheEntry(entries[i].getName(), entries[i].getValue());
                shiftEntries(i);
                entries[0] = savedEntry;
                numHits++;
                return entries[0].getValue();
            }
        }
        // If index not found, numMisses++, and return null
        numMisses++;
        return null;
    }

    public int getEntries(){
        return numEntries;
    }
    public int getHits(){
        return numHits;
    }
    public int getMisses(){
        return numMisses;
    }

    public void clear(){
        this.numEntries = 0;
        this.numHits = 0;
        this.numMisses = 0;
    }

    // Return true if cache is empty
    public boolean isEmpty(){
        return numEntries == 0;
    }

    @Override
    public String toString(){
        if(isEmpty()){
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Entries: ").append(getEntries()).append("\n");
        stringBuilder.append("Hits: ").append(getHits()).append("\n");
        stringBuilder.append("Misses: ").append(getMisses()).append("\n");

        for(int i = 0; i < numEntries; i++){
            stringBuilder.append("Name: ").append(entries[i].getName()).append(" Value: ").append(entries[i].getValue()).append("\n");
        }

        return stringBuilder.toString();
    }

    // shiftEntries takes an index endIdx and shifts all entries from index zero to endIdx - 1 one cell right
    public void shiftEntries(int endIdx){
        for(int i = endIdx; i > 0 && i < entries.length; i--){
            entries[i] = entries[i - 1];
        }
    }
}
