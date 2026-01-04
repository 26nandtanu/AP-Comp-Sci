import java.util.*;

public class CommonSubstringFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < 5; i++) {
            String a = scanner.next();
            String b = scanner.next();
            
            String leftToRightAB = findCommonSubstring(a, b);
            String leftToRightBA = findCommonSubstring(b, a);
            
            String rightToLeftAB = findCommonSubstring(new StringBuilder(a).reverse().toString(), new StringBuilder(b).reverse().toString());
            String rightToLeftBA = findCommonSubstring(new StringBuilder(b).reverse().toString(), new StringBuilder(a).reverse().toString());
            
            String commonChars = getCommonCharacters(leftToRightAB, leftToRightBA, rightToLeftAB, rightToLeftBA);
            
            if (commonChars.isEmpty()) {
                System.out.println("NONE");
            } else {
                System.out.println(commonChars);
            }
        }
        
        scanner.close();
    }
    
    private static String findCommonSubstring(String a, String b) {
        StringBuilder common = new StringBuilder();
        int index = 0;
        
        for (char c : a.toCharArray()) {
            index = b.indexOf(c, index);
            if (index != -1) {
                common.append(c);
                index++;
                b = b.substring(index); // Remove characters up to and including found character
                index = 0; // Reset index for next search
            }
        }
        
        return common.toString();
    }
    
    private static String getCommonCharacters(String s1, String s2, String s3, String s4) {
        StringBuilder result = new StringBuilder();
        
        for (char c = 'a'; c <= 'z'; c++) {
            if (s1.indexOf(c) != -1 && s2.indexOf(c) != -1 && s3.indexOf(c) != -1 && s4.indexOf(c) != -1) {
                result.append(c);
            }
        }
        
        return result.toString();
    }
}
