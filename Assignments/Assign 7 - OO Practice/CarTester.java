/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: CarTester.java
    Date: Nov 22, 2024
 Purpose: Tests the Car Class
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/


public class CarTester {
    public static void main(String[] args) {
        Car c1 = new Car(41);
        c1.setModel("Honda Accord");
        System.out.println("Adding 5 Gallons...");
        c1.addGas(5);
        System.out.println("Driving 100 miles...");
        c1.drive(100);
        System.out.println("---------------------------------------");
        System.out.println(c1.toString());
        
        System.out.println("");
        System.out.println("");
        
        Car c2 = new Car();
        c2.setModel("Toyota Camry");
        c2.setMPG(39);
        System.out.println("Adding 5 Gallons...");
        c2.addGas(5);
        System.out.println("Driving 100 miles...");
        c2.drive(100);
        System.out.println("---------------------------------------");
        System.out.println(c2.toString());
        
        System.out.println("");
        System.out.println("");
        
        Car c3 = new Car();
        c3.setModel("Subaru Forester");
        c3.setMPG(28);
        try { //throws exception here because gas is negative, this will not be counted
            c3.addGas(-3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println(e);
        }
        System.out.println("---------------------------------------");
        System.out.println(c3.toString());
        
        System.out.println("");
        System.out.println("");
        System.out.println("Number of Cars: " + Car.totalCars);
        System.out.println("Number of Miles: " + Car.totalMiles);
    }

}