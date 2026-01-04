/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Cal.java
    Date: Oct 18, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true){
            System.out.println("What day was the first day of the month? (-1 to quit)");
            int firstDay = input.nextInt();
            if(firstDay == -1){
                System.exit(0);
            } else {
                System.out.println("How many days are in the month");
                int numberOfDays = input.nextInt();
                
                System.out.println("M\tT\tW\tTH\tF\tS\tSu");
                
                    for (int j = 1; j <= numberOfDays+firstDay; j++) {
                        if(j%7 == 0){
                            System.out.println((j-firstDay)+"\t");
                        } else if (j<=firstDay){
                            System.out.print("\t");
                        } else {
                            System.out.print((j-firstDay)+"\t");
                        }
                    }
            }
            System.out.println("");
            System.out.println("-----------------------------------------------------");
            
            
        }
    }

}