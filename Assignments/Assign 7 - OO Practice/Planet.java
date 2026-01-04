
import java.util.InputMismatchException;

/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Planet.java
    Date: Nov 26, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/
public class Planet {

    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    //^^^^^^^^Static Variables^^^^^^^^^
    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    public static double daysPassed = 0;

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    // Instance Variables
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    private String name;
    private double orbitDays;
    private double totalDays;
    private int orbitsFin;
    private double daysLeftToNext;

    //######################
    // Contructors
    //######################
    public Planet() {
        name = "";
        orbitDays = 0;
        totalDays = 0;
        orbitsFin = 0;
        daysLeftToNext = 0;
    }

    public Planet(String name, double oDays) {
        this.name = name;
        orbitDays = oDays;
    }

    //***************************
    // Mutators
    //***************************
    public void addDays(double days) {
        if (days < 0){
            throw new InputMismatchException("Days cannot be negative"); //throws exception for negative values
        } else {
            totalDays += days;
        }
    }

    public void setName(String n) {
        name = n;
    }

    public void clear() {
        daysPassed -= totalDays;

        orbitDays = 0;
        totalDays = 0;
        orbitsFin = 0;
        daysLeftToNext = 0;
    }

    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    //Accsessors
    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    public String getName() {
        return name;
    }

    public int getNumOrbits() {
        orbitsFin = (int) (totalDays / orbitDays);
        return orbitsFin;
    }

    public double getDaysTowardNext() {
        if (getNumOrbits() < 1) {
            return totalDays;
        } else {
            daysLeftToNext = totalDays - (orbitsFin * orbitDays); 
            return daysLeftToNext;
        }
    }

    //toString
    public String toString() {
        return "Name: " + name + "\t" + "Orbits Finished: " + getNumOrbits() + "\t" + "Days towards next: " + getDaysTowardNext();
    }

}
