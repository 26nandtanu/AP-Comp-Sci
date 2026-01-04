/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: FloatingPoint.java
    Date: Sep 16, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/


public class FloatingPoint {
    public static void main(String[] args) {
        float anumber = (float) (1.693/10.0);
        float original = (float) 1000000.0;
        int i,j;
        for(i=0;i<10;i++){
            original *= anumber;
        } 
        for(j=0;j<10;j++){
            original /= anumber;
        }
        System.out.println(original);
    }

}