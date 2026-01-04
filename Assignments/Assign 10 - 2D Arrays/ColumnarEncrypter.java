/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: ColumnarEncrypter.java
    Date: Mar 9, 2025
 Purpose: The main functions required for it (blackbox)
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

import java.util.Arrays;

public class ColumnarEncrypter {
    private String keyword;       // Keyword used for encryption/decryption
    private char[][] grid;        // Grid to store characters for encryption/decryption
    private int[] keyOrder;       // Stores column positions sorted alphabetically

    public ColumnarEncrypter(String keyword) {
        this.keyword = keyword.toUpperCase();
        this.keyOrder = getKeyOrder(this.keyword);
    }

    // Determines the column order based on the alphabetical order of keyword letters
    private int[] getKeyOrder(String key) {
        int length = key.length();
        Character[] sortedKey = new Character[length];
        int[] order = new int[length];

        // Store the characters of the keyword
        for (int i = 0; i < length; i++) {
            sortedKey[i] = key.charAt(i);
        }

        // Sort the keyword in alphabetical order and remember original indices
        Arrays.sort(sortedKey);
        for (int i = 0; i < length; i++) {
            order[i] = key.indexOf(sortedKey[i]);
        }

        return order;
    }

    public String encrypt(String text) {
        text = text.toUpperCase().replaceAll("[^A-Z]", ""); // Remove non-letters

        int numRows = (int) Math.ceil((double) text.length() / keyword.length());
        grid = new char[numRows][keyword.length()];

        // Fill the grid row by row, padding with 'X' if necessary
        int index = 0;
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < keyword.length(); col++) {
                if (index < text.length()) {
                    grid[row][col] = text.charAt(index++);
                } else {
                    grid[row][col] = 'X'; // Padding with 'X'
                }
            }
        }

        printGrid("Encryption Grid:");

        // Read column-wise in sorted order
        StringBuilder cipherText = new StringBuilder();
        for (int colIndex : keyOrder) {
            for (int row = 0; row < numRows; row++) {
                cipherText.append(grid[row][colIndex]);
            }
        }

        return cipherText.toString();
    }

    public String decrypt(String cipherText) {
        int numRows = (int) Math.ceil((double) cipherText.length() / keyword.length());
        grid = new char[numRows][keyword.length()];

        // Fill the grid column-wise using the correct order
        int index = 0;
        for (int colIndex : keyOrder) {
            for (int row = 0; row < numRows; row++) {
                grid[row][colIndex] = cipherText.charAt(index++);
            }
        }

        printGrid("Decryption Grid:");

        // Read row-wise to reconstruct the plaintext
        StringBuilder plainText = new StringBuilder();
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < keyword.length(); col++) {
                plainText.append(grid[row][col]);
            }
        }

        return plainText.toString().replaceAll("X+$", ""); // Remove padding
    }

    private void printGrid(String message) {
        System.out.println(message);
        for (char[] row : grid) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
    }
}
