import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: EncryptTester.java
    Date: Mar 9, 2025
 Purpose: The one that establishes the interface 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class EncryptTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ColumnarEncrypter encrypter;  // Initialize ColumnarEncrypter object

        // Loop to continuously display the menu until the user chooses to quit
        while (true) {
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();  // Get the user's choice
            scanner.nextLine();  // Consume the leftover newline character

            if (choice == 3) {
                System.out.println("Goodbye!");
                break;  // Exit the loop and end the program
            }

            System.out.print("Enter keyword (no repeated letters, no spaces): ");
            String keyword = scanner.nextLine().toUpperCase();  // Get the keyword from user input
            // Validate the keyword (only uppercase letters, no duplicates)
            if (!keyword.matches("^[A-Z]+$") || hasDuplicateLetters(keyword)) {
                System.out.println("Invalid keyword. Only unique uppercase letters are allowed.");
                continue;  // If invalid, prompt the user again
            }

            encrypter = new ColumnarEncrypter(keyword);  // Initialize the ColumnarEncrypter with the keyword

            if (choice == 1) {  // Encrypt option
                System.out.print("Enter plaintext: ");
                String plaintext = scanner.nextLine();  // Get the plaintext from user input
                String cipherText = encrypter.encrypt(plaintext);  // Encrypt the plaintext
                System.out.println("Cipher Text: " + cipherText);  // Display the encrypted text
            } else if (choice == 2) {  // Decrypt option
                System.out.print("Enter ciphertext: ");
                String cipherText = scanner.nextLine();  // Get the cipher text from user input
                String plainText = encrypter.decrypt(cipherText);  // Decrypt the cipher text
                System.out.println("Plain Text: " + plainText);  // Display the decrypted text
            }
        }
    }

    // Helper method to check if the keyword contains duplicate letters
    private static boolean hasDuplicateLetters(String keyword) {
        for (int i = 0; i < keyword.length(); i++) {
            for (int j = i + 1; j < keyword.length(); j++) {
                if (keyword.charAt(i) == keyword.charAt(j)) {
                    return true;  // Return true if there are duplicate letters
                }
            }
        }
        return false;  // Return false if no duplicates are found
    }
}
