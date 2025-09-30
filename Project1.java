import com.wmai.cache.CacheEntry;
import com.wmai.cache.ArrayCache;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Scanner;

public class Project1{
    public static void main(String[] args){
        // Variable
        boolean keepRunning = true;
        String fileName = "";

        // Create a scanner
        Scanner input = new Scanner(System.in);

        // Validation for file name
        while(keepRunning){
            // Prompt user for query file
            System.out.print("Please enter query file name: ");
            fileName = input.nextLine();

            try{
                BufferedReader reader = new BufferedReader(new FileReader(fileName));
                keepRunning = false;
            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found. Please try again.");
            }
        }

        // Prompt user for size of cache
        System.out.print("Please enter a positive cache size: ");
        int cacheSize = input.nextInt();

        // Input validation on cacheSize, cacheSize must be positive
        while(cacheSize <= 0){
            System.out.println("Cache size must be a positive number!");
            System.out.print("Enter cache size: ");
            cacheSize = input.nextInt();
        }
        // Create ArrayCache
        ArrayCache arrayCache = new ArrayCache(cacheSize);

        // call simulate method
        simulate(arrayCache,fileName);

        // call printStats method
        printStats(arrayCache);

        // Close scanner
        input.close();
    }

    public static void simulate(ArrayCache arrayCache, String fileName){
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = reader.readLine()) != null){
                String[] input = line.split(":");
                String url = input[0];
                String ip = input[1];

                if(arrayCache.get(url) == null){
                    arrayCache.put(url, ip);
                }
                System.out.println(arrayCache.toString());
            }
        } catch (IOException e) {
            System.out.println("File not found!");
        }
    }
    public static void printStats(ArrayCache arrayCache){
        int total = arrayCache.getHits() + arrayCache.getMisses();
        double hitRate = (double) arrayCache.getHits() / total * 100;
        double missRate = (double) arrayCache.getMisses() / total * 100;

        System.out.printf(" Hit Rate: %.2f%%\n", hitRate);
        System.out.printf("Miss Rate: %.2f%%\n", missRate);
    }
}
