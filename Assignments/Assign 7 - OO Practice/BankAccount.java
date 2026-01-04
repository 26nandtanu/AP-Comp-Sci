
import java.util.InputMismatchException;

/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: BankAccount.java
    Date: Nov 26, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/
public class BankAccount {

    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    //^^^^^^^^Static Variables^^^^^^^^^
    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    public static int numUsers = 0; //user number increased when new BankAccount Object created
    public static double totalMoney = 0; //money added whenever individual money is added

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    // Instance Variables
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    private String name;
    private double balance;
    private double interest;

    //######################
    // Contructors
    //######################
    public BankAccount() {
        name = "";
        balance = 0;
        interest = 0;
        numUsers++;
    }

    public BankAccount(String n) {
        name = n;
        balance = 0;
        interest = 0;
        numUsers++;
    }

    public BankAccount(String n, double b) {
        name = n;
        balance = b;
        interest = 0;
        numUsers++;
        totalMoney += b;
    }

    //***************************
    // Mutators
    //***************************
    public void setName(String n) {
        name = n;
    }

    public void addMoney(double amount) {
        if (amount < 0){
            throw new InputMismatchException("You cannot add a negative amount of money");
        } else {
            balance += amount;
            totalMoney += amount;
        }
    }

    public void computeInterest(double rate) {
        interest = balance * (rate / 100);
        interest = interest * 100; //move the decimal over 2 places
        interest = (int) (interest + .5); //add .5 and then chop off decimal
        interest = interest / 100; //move the decimal place back
        balance += interest;
        totalMoney += interest;
    }

    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    //Accsessors
    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public double getInterest() {
        return interest;
    }

    //toString
    public String toString() {
        return name + "\t\t\t" + balance + "\t\t" + interest;
    }
}
