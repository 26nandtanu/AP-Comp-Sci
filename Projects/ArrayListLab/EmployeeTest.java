/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: EmployeeTest.java
    Date: Feb 5, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList emps = new ArrayList();
        emps.add(new Employee ("Jeff Resary", 100000));
        emps.add(new Employee ("Zananine Zidane", 80000));
        
        for (int i = 0; i < emps.size(); i++) {
            System.out.println(emps.get(i).toString());
            System.out.println("");
        }
        
        System.out.println("---------------------------------------------");
        System.out.println("");
        
        emps.add(1, new Employee ("John Smith", 120000));
        
        for (int i = 0; i < emps.size(); i++) {
            System.out.println(emps.get(i).toString());
            System.out.println("");
        }
        
        System.out.println("---------------------------------------------");
        System.out.println("");
        
        emps.remove(0);
        
        for (int i = 0; i < emps.size(); i++) {
            System.out.println(emps.get(i).toString());
            System.out.println("");
        }
        
        System.out.println("---------------------------------------------");
        System.out.println("");
        
        Employee t1 = (Employee)emps.get(0);
        Employee t2 = (Employee)emps.get(1);
        
        if(t1.getSalary()==t2.getSalary()){
            System.out.println("Salaries are Equal");
        } else if (t1.getSalary()>t2.getSalary()){
            System.out.println("Higher Salary: " + t1.getName());
        } else {
            System.out.println("Higher Salary: " + t2.getName());
        }
        
        System.out.println("---------------------------------------------");
        System.out.println("");
        
        for (int i = emps.size()-1;i >= 0; i--) {
            emps.remove(i);
        }
        
        for (int i = 0; i < emps.size(); i++) {
            System.out.println(emps.get(i).toString());
            System.out.println("");
        }
        
    }

}