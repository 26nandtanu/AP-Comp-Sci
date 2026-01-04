/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Robot.java
    Date: Oct 2, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class Robot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Size: ");
        int size = input.nextInt();
        
        System.out.print(" ");
        for (int i = 1; i < (size*3); i++) {
            System.out.print("*-");
        }System.out.print("*");
        System.out.println("");
        
        
        System.out.print("/");
        for (int i = 1; i < (size*3)*2; i++) {
            System.out.print(" ");
        }
        System.out.print("\\");
        System.out.println("");
        
        System.out.print("|");
        for (int i = 0; i < size*3-2; i++) {
            System.out.print(" ");
        }
        System.out.print("0 0");
        for (int i = 0; i < size*3-2; i++) {
            System.out.print(" ");
        }
        System.out.print("|");
        System.out.println("");
        
        System.out.print("|");
        for (int i = 0; i < size * 3-2; i++) {
            System.out.print(" ");
        }
        System.out.print("^^^");
        for (int i = 0; i < size * 3-2; i++) {
            System.out.print(" ");
        }
        System.out.print("|");
        System.out.println("");
        
        for (int i = 1; i < size*3+1; i++) {
            System.out.print("_");
        }
        System.out.print("o");
        for (int i = 1; i < size*3+1; i++) {
            System.out.print("_");
        }
        System.out.println("");
    }

}