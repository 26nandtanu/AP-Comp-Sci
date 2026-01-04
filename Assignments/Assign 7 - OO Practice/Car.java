/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪
    File: Car.java
    Date: Nov 18, 2024
 Purpose: Shows different cars. Takes in mileage and gas and calclutes the gas left after driving given miles.
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli
♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class Car {

    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    //^^^^^^^^Static Variables^^^^^^^^^
    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    public static double totalMiles = 0;
    public static int totalCars = 0;

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    // Instance Variables
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    private int mpg;
    private double fuel;
    private String carModel;

    //######################
    // Contructors
    //######################
    public Car() { //used when there is an object created without a parameter in it
        mpg = 0;
        fuel = 0;
        carModel = "";
        totalCars++;
    }

    public Car(int mpg) { //used when there is an object created with a parameter
        this.mpg = mpg;
        fuel = 0;
        carModel = "";
        totalCars++;
    }

    //***************************
    // Mutators
    //***************************
    public void setMPG(int efficiency) { //sets the efficiency/mpg of the car if not set in the one arg constructor
        mpg = efficiency;
    }

    public void addGas(double gas) { //adds gas to the fuel 
        if (gas < 0) { //throws exception if the gas is less than 0 gallons
            throw new IndexOutOfBoundsException("Cannot add negative gas");
        } else {
            fuel += gas;
        }
    }

    public void setModel(String model) { //sets the model of the car, almost like name
        carModel = model;
    }

    public void drive(double miles) { //subtracts the amount of gas used after driving input amount
        double gasUsed = miles / mpg;
        fuel -= gasUsed;
        totalMiles += miles;
    }

    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    //Accsessors
    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    public int getMPG() { //accessor for the mpg
        return mpg;
    }

    public double getFuel() { //accessor for the fuel
        return fuel;
    }

    public String getModel() { //accessor for the model
        return carModel;
    }

    //toString
    public String toString() { //prints out stats for the car in one command
        return "Name: " + carModel + "\t MPG: " + mpg + "\t Fuel: " + fuel;
    }

}
