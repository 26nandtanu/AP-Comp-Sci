/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: TidBitStore.java
    Date: Sep 30, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class TidBitStore {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //inputs from user
        System.out.println("Please enter interest of product: ");
        double start = input.nextDouble();
        System.out.println("Please enter annual interest rate, only numbers por favor: ");
        double apr = input.nextDouble();
        System.out.println("Please enter down payment percentage, only numbers por favor: ");
        double temp = input.nextDouble(); //store in temporary varibale since this won't be used ever again~!

        //down payment
        double down = start * (temp / 100);//divide the percent by 100 so that you get the down
        System.out.println("Your down payment = " + down); //prints out the down payment

        //calculations and output
        System.out.format("----------------------------------------------------------------------------------------%n");
        System.out.format("                                      PAYMENT CALCULATOR                            %n");
        System.out.format("----------------------------------------------------------------------------------------%n");
        System.out.format("%-10s%-20s%-15s%-15s%-15s%-20s%n", "Month", "Balance Start", "Principal", "Interest", "Payment", "Balance End");
        System.out.format("%-10s%-20s%-15s%-15s%-15s%-20s%n", "-----", "-------------", "---------", "--------", "-------", "-----------");

        start = start - down;
        double payment = start * 0.05;
        double totalInterest = 0;
        double interest;
        double principal;
        double end;

        int month;
        for (month = 1; start > payment; month++) {
            //start of loop
            interest = start * ((apr / 12) / 100);
            interest = interest * 100; //move the decimal over 2 places
            interest = (int) (interest + .5); //add .5 and then chop off decimal
            interest = interest / 100; //move the decimal place back
            principal = payment - interest;
            principal = principal * 100; //move the decimal over 2 places
            principal = (int) (principal + .5); //add .5 and then chop off decimal
            principal = principal / 100; //move the decimal place back
            end = start - principal;
            end = end * 100; //move the decimal over 2 places
            end = (int) (end + .5); //add .5 and then chop off decimal
            end = end / 100; //move the decimal place back
            System.out.format("%-,10d%-,20.2f%-,15.2f%-,15.2f%-,15.2f%-,20.2f%n", month, start, principal, interest, payment, end);
            start = end;
            totalInterest = totalInterest + interest;
        }
        interest = start * ((apr / 12) / 100);
        interest = interest * 100; //move the decimal over 2 places
        interest = (int) (interest + .5); //add .5 and then chop off decimal
        interest = interest / 100; //move the decimal place back
        payment = start + interest;
        principal = payment - interest;
        principal = principal * 100; //move the decimal over 2 places
        principal = (int) (principal + .5); //add .5 and then chop off decimal
        principal = principal / 100; //move the decimal place back
        end = start - principal;
        end = end * 100; //move the decimal over 2 places
        end = (int) (end + .5); //add .5 and then chop off decimal
        end = end / 100; //move the decimal place back
        totalInterest = totalInterest + interest;
        System.out.format("%-,10d%-,20.2f%-,15.2f%-,15.2f%-,15.2f%-,20.2f%n", month, start, principal, interest, payment, end);
        
        
        System.out.format("%s%.2f%n", "Total Interest: ", totalInterest);
    }

}
