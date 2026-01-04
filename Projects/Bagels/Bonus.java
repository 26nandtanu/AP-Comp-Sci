/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Bonus.java
    Date: Jun 5, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class Bonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            int bagelCounter = 1;
            int letterCounter = 0;
            System.out.print("Enter number of bagels (-1 to quit): ");
            int numBagels = input.nextInt();
            if (numBagels == -1) {
                System.exit(0);
            }
            System.out.print("Enter hill limit (1 - 15): ");
            int hillLimit = input.nextInt();
            System.out.print("Enter bad bagel frequency: ");
            int badFreq = input.nextInt();
            System.out.println("Enter 15 character String to fill the hill: ");
            String str = input.next();

            while (numBagels > 0) {
                for (int r = 1; r < hillLimit; r++) {
                    for (int c = 0; c < r; c++) {
                        if (numBagels <= 0) {
                            break;
                        }
                        if (c == 0) {
                            if (numBagels > r) {
                                System.out.print(Integer.toHexString(r) + " ");
                            } else {
                                System.out.print(Integer.toHexString(numBagels) + " ");
                            }
                        }
                        if (bagelCounter % badFreq == 0) {
                            System.out.print("#");
                        } else {
                            if (letterCounter == 15) {
                                letterCounter = 0;
                            }
                            System.out.print(str.substring(letterCounter, letterCounter+1));
                            letterCounter++;
                        }
                        numBagels--;
                        bagelCounter++;
                    }
                    System.out.println("");
                }
                for (int r = hillLimit; r > 1; r--) {
                    for (int c = 0; c < r; c++) {
                        if (numBagels <= 0) {
                            break;
                        }
                        if (c == 0) {
                            if (numBagels > r) {
                                System.out.print(Integer.toHexString(r) + " ");
                            } else {
                                System.out.print(Integer.toHexString(numBagels) + " ");
                            }
                        }
                        if (bagelCounter % badFreq == 0) {
                            System.out.print("#");
                        } else {
                            if (letterCounter == 15) {
                                letterCounter = 0;
                            }
                            System.out.print(str.substring(letterCounter, letterCounter + 1));
                            letterCounter++;
                        }
                        numBagels--;
                        bagelCounter++;
                    }
                    System.out.println("");
                }
            }
        }
    }

}