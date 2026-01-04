/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: CoffeeSeller.java
    Date: Apr 2, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class CoffeeSeller {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("How many bags (-1 to quit): ");
            int bags = input.nextInt();

            if (bags == -1) {
                System.exit(0);
            } else if (bags <= 0) {
                System.out.println("Invalid Input. Bags cannot be 0 or negative.");
            } else {
                int large = 0;
                int medium = 0;
                int small = 0;

                double cost = bags * 5.25;

                while (bags > 0) {
                    if (bags > 15) {
                        if (bags >= 20) {
                            bags -= 20;
                            large++;
                        } else {
                            bags = 0;
                            large++;
                        }
                    } else if (bags > 5) {
                        if (bags >= 10) {
                            bags -= 10;
                            medium++;
                        } else {
                            if (bags > 5) {
                                bags = 0;
                                medium++;
                            } else {
                                bags -= 5;
                                small++;
                            }
                        }
                    } else {
                        bags = 0;
                        small++;
                    }

                }

                cost += 2 * large + medium + .5 * small;

                System.out.println("----------------------");
                System.out.println("Large Boxes: " + large);
                System.out.println("Medium Boxes: " + medium);
                System.out.println("Small Boxes: " + small);
                System.out.println("Total Cost: " + cost);
                System.out.println("----------------------");
            }
        }

    }
}
