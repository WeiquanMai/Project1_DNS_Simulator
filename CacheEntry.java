package com.wmai.cache;

public class CacheEntry{
    // Variables
    private String name;
    private String value;

    // Constructor
    public CacheEntry(String name, String value){
        this.name = name;
        this.value = value;
    }

    // Accessors and Mutators
    public String getName(){
        return this.name;
    }
    public String getValue(){
        return this.value;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setValue(String value){
        this.value = value;
    }

    // Return a string that contains the labeled name and value
    @Override
    public String toString(){
        return "Name: " + getName() + " Value: " + getValue();
    }
}
