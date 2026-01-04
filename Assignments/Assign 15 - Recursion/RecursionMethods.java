/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: RecursionMethods.java
    Date: Apr 2, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/


public class RecursionMethods {
   
public static int GCF (int num1, int num2, int candidate) {
        if (num1%candidate == 0 && num2%candidate == 0) { 
            return candidate;
        } else {
            return GCF(num1, num2, candidate -1); //if the cadidate value is right, moves down and does it again (recursion)
        }
    }
    
    public static double raise (int base, int power) {
        //base case
        if (power < 0) {
            return Math.pow(base, power);
        } else if (power == 0) {
            return 1;
        }
        else {
            return base * raise (base, power-1);
        }
    }
}