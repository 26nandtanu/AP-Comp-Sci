
/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: ConvertLogic.java
    Date: Apr 2, 2025
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

import java.math.BigInteger;

public class ConvertLogic {
    public static String[] convert(String input, String type) {
        BigInteger number;

        switch (type) {
            case "binary":
                number = new BigInteger(input, 2);
                break;
            case "decimal":
                number = new BigInteger(input);
                break;
            case "hex":
                number = new BigInteger(input, 16);
                break;
            default:
                throw new IllegalArgumentException("Invalid type");
        }

        String binary = toBinary(number);
        String decimal = number.toString();
        String hex = toHex(number);

        return new String[]{binary, decimal, hex};
    }

    private static String toBinary(BigInteger number) {
        StringBuilder binary = new StringBuilder();
        BigInteger two = BigInteger.valueOf(2);
        BigInteger zero = BigInteger.ZERO;

        BigInteger temp = number;
        while (temp.compareTo(zero) > 0) {
            binary.insert(0, temp.mod(two));
            temp = temp.divide(two);
        }
        return binary.length() > 0 ? binary.toString() : "0";
    }

    private static String toHex(BigInteger number) {
        StringBuilder hex = new StringBuilder();
        BigInteger sixteen = BigInteger.valueOf(16);
        BigInteger zero = BigInteger.ZERO;
        char[] hexChars = "0123456789ABCDEF".toCharArray();

        BigInteger temp = number;
        while (temp.compareTo(zero) > 0) {
            hex.insert(0, hexChars[temp.mod(sixteen).intValue()]);
            temp = temp.divide(sixteen);
        }
        return hex.length() > 0 ? hex.toString() : "0";
    }
}
