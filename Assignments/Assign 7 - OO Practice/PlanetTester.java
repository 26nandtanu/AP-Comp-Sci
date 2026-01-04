
import java.util.InputMismatchException;

/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: PlanetTester.java
    Date: Nov 26, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/


public class PlanetTester {
    public static void main(String[] args) {
        //create two planets
        Planet p1 = new Planet("Earth", 365.3);
        Planet p2 = new Planet("Mars", 686.98);
        //adds 500 days
        Planet.daysPassed += 500;
        p1.addDays(500); 
        p2.addDays(500);
        System.out.println("Adding 500 days");
        System.out.println("");
        
        //trys to add -200 days
        try {
            p1.addDays(-200); //throws exception due to negative input
        } catch (InputMismatchException e) {
            System.out.println(e);
            System.out.println("");
        }
        
        //the summary
        System.out.println("Days Passed: " + Planet.daysPassed);
        System.out.println(p1.toString());
        System.out.println(p2.toString());
    }

}