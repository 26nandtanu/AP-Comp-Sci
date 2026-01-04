import java.util.Scanner;

public class AnagramChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input strings
        System.out.print("Enter first string: ");
        String s1 = input.nextLine();
        System.out.print("Enter second string: ");
        String s2 = input.nextLine();

        // Output result
        if (isAnagram(s1, s2)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        
    }

    public static boolean isAnagram(String s1, String s2) {
        // Clean strings: Remove non-alphanumeric characters, ignore spaces, and convert to lowercase
        s1 = s1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        s2 = s2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Convert to char arrays
        char[] charArray1 = s1.toCharArray();
        char[] charArray2 = s2.toCharArray();

        // Sort char arrays
        java.util.Arrays.sort(charArray1);
        java.util.Arrays.sort(charArray2);

        // Compare sorted arrays
        return java.util.Arrays.equals(charArray1, charArray2);
    }
}
