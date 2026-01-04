/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Student.java
    Date: Mar 18, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class Student extends Person{
    private String major;
    public Student (String n, String y, String m) {
        super(n,y);
        major = m;
    }
    
    @Override
    public String toString() {
        return super.toString() +"\t" + major;
    }

}