/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: CastleStairs.java
    Date: Sep 16, 2024
 Purpose: Castle Stairs Assignment (no bonuses)
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class CastleStairs {

    public static Scanner input = new Scanner(System.in);

    public static void normal() {
        System.out.println("Size of stairs, 1<=INPUT<=200");
        int size = input.nextInt();

        if (!(size <= 200 && size >= 1)) {
            System.out.println("Invalid Input");
        } else {
            int i;
            for (i = 1; i <= size; i++) { //number of rows
                for (int j = 1; j <= size - i; j++) { //spaces before the boxes, reduces per row
                    System.out.print("    ");
                }
                for (int k = 1; k <= i; k++) { //the upper part of the box with + and -s
                    System.out.print("+---");
                }
                System.out.print("+");
                System.out.println("");
                for (int l = 1; l <= size - i; l++) {
                    System.out.print("    "); //spaces before the | |
                }
                for (int m = 1; m <= i; m++) {
                    System.out.print("|   "); //prints out | after the +---
                }
                System.out.print("|");
                System.out.println("");
            }
            for (i = 1; i <= size; i++) {
                System.out.print("+---"); //Last row to finish off the stairs, the upper code only shows the +---+, |   | but not the last row of +---+
            }
            System.out.print("+"); //ends the +---+ rows because the last one cannot be repeated
            System.out.println("");
        }
        System.out.println("");
    }

    public static void messageStairs() {
        System.out.println("Size of stairs, 1<=INPUT<=200");
        int size = input.nextInt();

        System.out.println("What's your message?");
        String Message = input.nextLine();

        if (!(size <= 200 && size >= 1)) {
            System.out.println("Invalid Input");
        } else {
            int i;
            for (i = 1; i <= size; i++) {
                for (int j = 1; j <= size - i; j++) {
                    System.out.print("    ");
                }
                for (int k = 1; k <= i; k++) {
                    System.out.print("+---");
                }
                System.out.print("+");
                System.out.println("");
                for (int l = 1; l <= size - i; l++) {
                    System.out.print("    ");
                }
                for (int m = 1; m <= i; m++) {
                    System.out.print("|   ");
                }
                System.out.print("|");
                System.out.println("");
            }
            for (i = 1; i <= size; i++) {
                System.out.print("+---");
            }
            System.out.print("+");
            System.out.println("");
        }
    }

    public static void stadium() {
        System.out.println("Size of stairs, 1<=INPUT<=200");
        int size = input.nextInt();

        if (!(size <= 200 && size >= 1)) {
            System.out.println("Invalid Input");
        } else {

        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("Menu:");
            System.out.println("0: Exit");
            System.out.println("1: Normal");
//            System.out.println("2: Message Stairs");
            int option = input.nextInt();
            switch (option) {
                case 0 ->
                    System.exit(0);
                case 1 ->
                    normal();
                case 2 ->
                    messageStairs();
                default ->
                    System.out.println("Not an option. Don't mess with the program.");
            }
        }
    }

}
