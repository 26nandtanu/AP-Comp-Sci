/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Person.java
    Date: Mar 18, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/


public class Person {
    private String name;
    private String yob; // example 9/21/1968
    
    public Person(String n, String y) {
        name = n;
        yob = y;
    }
    
    @Override
    public String toString(){
        return String.format("%-20s %-20s", name, yob);
    }

}