
/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: HistorianHysteria.java
    Date: Dec 1, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

import java.io.*;
import java.util.*;

public class HistorianHysteria {

    public static void main(String[] args) {
        
        List<Integer> leftList = new ArrayList<>();
        List<Integer> rightList = new ArrayList<>();

        // Step 1: Read the file and populate the lists
        try (BufferedReader br = new BufferedReader(new FileReader("txtFiles/HH1.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] columns = line.split("\\s+"); // Adjust delimiter if necessary
                if (columns.length >= 2) {
                    leftList.add(Integer.parseInt(columns[0]));
                    rightList.add(Integer.parseInt(columns[1]));
                } else {
                    System.out.println("Invalid line (less than two columns): " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.err.println("Error parsing a number: " + e.getMessage());
            return;
        }

        // Step 2: Count occurrences in the right list
        Map<Integer, Integer> rightCountMap = new HashMap<>();
        for (int num : rightList) {
            rightCountMap.put(num, rightCountMap.getOrDefault(num, 0) + 1);
        }

        // Step 3: Calculate the similarity score
        int similarityScore = 0;
        for (int num : leftList) {
            int countInRight = rightCountMap.getOrDefault(num, 0);
            similarityScore += num * countInRight;
        }

        // Step 4: Print the similarity score
        System.out.println("Similarity score: " + similarityScore);
    }

}
