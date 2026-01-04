/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: RecursionClient.java
    Date: Apr 2, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class RecursionClient {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Recursion!");

        while (true) {
            System.out.println("Choose an Option: ");
            System.out.println("1: Find the GCF");
            System.out.println("2: Raise integer to a power");
            System.out.println("3: Exit");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    //takes in input from user (data collection)
                    System.out.println("Number 1: ");
                    int num1 = input.nextInt();
                    System.out.println("Number 2: ");
                    int num2 = input.nextInt();
                    
                    int candidate = Math.min(num1, num2);

                    System.out.println("Answer: " + RecursionMethods.GCF(num1, num2, candidate));
                    break;
                case 2:
                    //takes in input from user (data collection)
                    System.out.println("Base: ");
                    int base = input.nextInt();
                    System.out.println("Exponent: ");
                    int power = input.nextInt();

                    System.out.println("Answer: " + RecursionMethods.raise(base, power));
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice"); //gives error if choice is not one of the switch cases
            }
            System.out.println("");
        }
    }

}
