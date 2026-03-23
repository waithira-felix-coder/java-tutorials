// This program calculates the mean, median, and mode of a given array of integers representing speeds. It uses basic Java constructs such as loops, arrays, and HashMaps to perform the calculations and prints the results to the console.

import java.util.*;

public class Statistics {

    public static void main(String[] args) {

        int[] speed = {99,86,87,88,111,86,103,87,94,78,77,85,86};

        // Mean
        int sum = 0;
        for(int num : speed) {
            sum += num;
        }
// Cast to double to get a more accurate mean value
        double mean = (double) sum / speed.length;
        System.out.println("Mean: " + mean);

        // Median
        Arrays.sort(speed);
        double median;

        // If the length of the array is even, the median is the average of the two middle numbers
        if(speed.length % 2 == 0) {
            median = (speed[speed.length/2] + speed[speed.length/2 - 1]) / 2.0;
        } else {
            median = speed[speed.length/2];
        }

        System.out.println("Median: " + median);

        // Mode
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count the frequency of each number in the array
        for(int num : speed) {
            map.put(num, map.getOrDefault(num,0)+1);
        }
// Find the number with the highest frequency (mode)
        int mode = speed[0];
        int maxCount = 0;

// Iterate through the map to find the mode
        for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
            if(entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mode = entry.getKey();
            }
        }

        System.out.println("Mode: " + mode);
    }
}
