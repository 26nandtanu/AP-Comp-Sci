
import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: PerfectNumAnalyzer.java
    Date: Aug 6, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/
public class PerfectNumAnalyzer {

    /* prompts the user for a number and then reports whether the
number is perfect, deficient or abundant, calls the divisorSum method
to find the number of proper divisors for any number*/
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number to find if its perfect, deficient, or abundant: ");
        int userNum = input.nextInt();
        if (divisorSum(userNum) == userNum) {
            System.out.println("------------------------------------------------");
            System.out.println("Perfect");
        } else if (divisorSum(userNum) < userNum) {
            System.out.println("------------------------------------------------");
            System.out.println("Deficient");
        } else {
            System.out.println("------------------------------------------------");
            System.out.println("Abundant");
        }
    }

    /* takes in an integer and calls isDivisor in a loop to determine
whether or not each possible divisor evenly divides the number*/
    public static int divisorSum(int number) {
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (isDivisor(number, i)) {
                sum += i;
            }
        }
        return sum;
    }

    /* takes in an two integers, returns true if the second is a divisor of
the first*/
    public static boolean isDivisor(int num, int divisor) {
        return num % divisor == 0;
    }

}
