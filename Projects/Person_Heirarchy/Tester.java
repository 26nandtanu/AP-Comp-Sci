/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Tester.java
    Date: Mar 18, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class Tester {
    public static void main(String[] args) {
        Person p1 = new Person("Mark Zuckerburg", "09/21/1968");
        System.out.println(p1.toString());
        
        Student s1 = new Student("Ian TommyFun Tompson", "2003", "Irish Step Dancing");
        System.out.println(s1.toString());
        
        Instructor i1 = new Instructor("Chris WildMan Guba", "1901", 1000000);
        System.out.println(i1.toString());
        
    }

}