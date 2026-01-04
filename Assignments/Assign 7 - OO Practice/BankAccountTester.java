
import java.util.InputMismatchException;

/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: BankAccountTester.java
    Date: Nov 26, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class BankAccountTester {
    public static void main(String[] args) {
        
        BankAccount b1 = new BankAccount();
        b1.setName("John");
        b1.addMoney(1200); //add 1200 to John
        System.out.println("Adding 1200 to John's Account"); 
        b1.addMoney(500); //add 500 to John
        System.out.println("Adding 500 to John's Account");
        
        
        System.out.println("");
        BankAccount b2 = new BankAccount("Mary", 2000);
        b2.addMoney(500);
        System.out.println("Adding 500 to Mary's Account");
        System.out.println("");
        
        try{
            b2.addMoney(-200); //trys to add -200 to Mary but this does not work
        } catch (InputMismatchException e) { //catches the expection and handles it
            System.out.println(e);
            System.out.println("");
        }
        
        System.out.println(b1.toString());
        System.out.println(b2.toString());
        System.out.println("");
        
        System.out.println("Interest Computed for 4%"); //interest computed for both accounts
        System.out.println("");
        
        b1.computeInterest(4);
        b2.computeInterest(4);
        
        System.out.println(b1.toString());
        System.out.println(b2.toString());
        
        System.out.println("Total users: " + BankAccount.numUsers); //gives the total number of users
        System.out.println("Total Balance: " + BankAccount.totalMoney); //gives the total amount of balance in the accounts
    }

}