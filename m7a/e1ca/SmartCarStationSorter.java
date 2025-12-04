

import java.util.Arrays;

/**
 * SmartCarStationSorter
 * Author: Kelvin Ngeno
 * Date: December 3, 2025
 */
public class SmartCarStationSorter {
    public static void main(String[] args) {
        System.out.println("SmartCarStationSorter");
        System.out.println("Kelvin Ngeno");
        System.out.println("Executed: December 3, 2025\n");

        String[] stationCodes = {
            "AZ14", "BX22", "CT09", "AX13", "AZ12",
            "CX10", "BX11", "AZ01", "CT11", "CX05"
        };

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(stationCodes) + "\n");

        LSDStringSort.sort(stationCodes, 4); // Code length = 4

        System.out.println("After LSD Sorting:");
        System.out.println(Arrays.toString(stationCodes));
    }
}