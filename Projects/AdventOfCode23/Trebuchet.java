/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Trebuchet.java
    Date: Nov 18, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Trebuchet {

    public static void main(String[] args) {
// Path to the calibration document
        String filePath = "txtFiles\\input.txt";
        int totalSum = 0; // Variable to store the total sum of calibration values

        // Map for converting spelled-out digits to numeric values
        Map<String, String> digitMap = new HashMap<>();
        digitMap.put("one", "1");
        digitMap.put("two", "2");
        digitMap.put("three", "3");
        digitMap.put("four", "4");
        digitMap.put("five", "5");
        digitMap.put("six", "6");
        digitMap.put("seven", "7");
        digitMap.put("eight", "8");
        digitMap.put("nine", "9");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                // Variables to hold the first and last "digit" (numeric or spelled-out)
                String firstDigit = null;
                String lastDigit = null;

                // Split the line into words
                String[] words = line.split("[^a-zA-Z0-9]"); // Split by non-alphanumeric characters

                // Find the first digit (numeric or spelled-out)
                for (String word : words) {
                    if (word.isEmpty()) continue;
                    if (digitMap.containsKey(word.toLowerCase())) {
                        firstDigit = digitMap.get(word.toLowerCase());
                        break;
                    } else if (word.matches("\\d")) {
                        firstDigit = word;
                        break;
                    }
                }

                // Find the last digit (numeric or spelled-out)
                for (int i = words.length - 1; i >= 0; i--) {
                    String word = words[i];
                    if (word.isEmpty()) continue;
                    if (digitMap.containsKey(word.toLowerCase())) {
                        lastDigit = digitMap.get(word.toLowerCase());
                        break;
                    } else if (word.matches("\\d")) {
                        lastDigit = word;
                        break;
                    }
                }

                // Combine the digits to form a two-digit number
                if (firstDigit != null && lastDigit != null) {
                    int value = Integer.parseInt(firstDigit + lastDigit);
                    totalSum += value;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }

        // Print the final result
        System.out.println("The sum of all calibration values is: " + totalSum);
    }
}
