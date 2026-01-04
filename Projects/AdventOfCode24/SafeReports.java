/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: SafeReports.java
    Date: Dec 2, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

import java.io.*;
import java.util.*;

public class SafeReports {

    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("txtFiles/RNR.txt"))) {
            String line;
            int safeCount = 0;

            while ((line = br.readLine()) != null) {
                if (isSafeWithDampener(line)) {
                    safeCount++;
                }
            }

            System.out.println("Number of safe reports: " + safeCount);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    public static boolean isSafe(String report) {
        String[] levelsStr = report.trim().split("\\s+");
        int[] levels = Arrays.stream(levelsStr).mapToInt(Integer::parseInt).toArray();

        // Calculate differences between consecutive levels
        int[] diffs = new int[levels.length - 1];
        for (int i = 0; i < levels.length - 1; i++) {
            diffs[i] = levels[i + 1] - levels[i];
        }

        // Check if all differences are within the range [1, 3] (increasing) or [-3, -1] (decreasing)
        boolean isIncreasing = Arrays.stream(diffs).allMatch(diff -> diff >= 1 && diff <= 3);
        boolean isDecreasing = Arrays.stream(diffs).allMatch(diff -> diff >= -3 && diff <= -1);

        return isIncreasing || isDecreasing;
    }
    
    public static boolean isSafeWithDampener(String report) {
        String[] levelsStr = report.trim().split("\\s+");
        int[] levels = Arrays.stream(levelsStr).mapToInt(Integer::parseInt).toArray();

        // Check if the report is already safe
        if (isSafe(report)) {
            return true;
        }

        // Try removing each level and check if the modified report is safe
        for (int i = 0; i < levels.length; i++) {
            // Create a new array with one level removed
            int[] modifiedLevels = new int[levels.length - 1];
            for (int j = 0, k = 0; j < levels.length; j++) {
                if (j != i) {
                    modifiedLevels[k++] = levels[j];
                }
            }

            // Convert the modified array back to a string
            String modifiedReport = Arrays.stream(modifiedLevels)
                                          .mapToObj(String::valueOf)
                                          .reduce((a, b) -> a + " " + b)
                                          .orElse("");

            if (isSafe(modifiedReport)) {
                return true;
            }
        }

        return false;
    }

}
