/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: BagelTest.java
    Date: May 30, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class BagelTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bagelCounter = 1;
        while (true) {
            System.out.print("Enter the number of bagels (-1 to quit): ");
            int bagels = input.nextInt();
            if (bagels == -1) {
                System.exit(0);
            }
            System.out.print("Enter Hill Limit: ");
            int hillLimit = input.nextInt();
            System.out.print("Enter bad bagel frequency: ");
            int badFreq = input.nextInt();

            while (bagels > 0) {
                for (int r = 1; r <= hillLimit; r++) {
                    for (int c = 0; c < r; c++) {
                        if (bagels <= 0) {
                            break;
                        }
                        if (c == 0) {
                            if (bagels >= r) {
                                System.out.print(Integer.toHexString(r) + " ");
                            } else {
                                System.out.print(Integer.toHexString(bagels) + " ");
                            }
                        }
                        if (bagelCounter % badFreq == 0) {
                            System.out.print("#");
                        } else {
                            System.out.print("O");
                        }
                        bagels--;
                        bagelCounter++;
                    }
                    System.out.println("");
                }
                for (int r = hillLimit - 1; r > 1; r--) {
                    for (int c = 0; c < r; c++) {
                        if (bagels <= 0) {
                            break;
                        }
                        if (c == 0) {
                            if (bagels >= r) {
                                System.out.print(Integer.toHexString(r) + " ");
                            } else {
                                System.out.print(Integer.toHexString(bagels) + " ");
                            }
                        }
                        if (bagelCounter % badFreq == 0) {
                            System.out.print("#");
                        } else {
                            System.out.print("O");
                        }
                        bagels--;
                        bagelCounter++;
                    }
                    System.out.println("");
                }
            }
        }
    }
}
