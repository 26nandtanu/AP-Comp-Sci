
import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: TriangleCalculator.java
    Date: Jul 11, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class TriangleCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //set global variables
        int n1,n2,n3;
        int lowest, middle, highest;
        
        //get inputs
        System.out.println("Enter 1st Side:");
        n1 = input.nextInt();
        System.out.println("Enter 2nd Side:");
        n2 = input.nextInt();
        System.out.println("Enter 3rd Side:");
        n3 = input.nextInt();
        
        //max side into variables
        //a is lowest
        if (n1<=n2 && n1<=n3) {
            lowest = n1;
            if (n2<=n3){
                middle = n2;
                highest = n3;
            } else {
            middle = n3;
            highest = n2;
            }
        } else if (n2<=n1 && n2 <=n3){
            lowest = n2;
            if(n1<=n3){
                middle = n1;
                highest = n3;
            } else {
                middle = n3;
                highest = n1;
            }
        } else {
            lowest = n3;
            
            if (n1<=n2){
                middle = n1;
                highest = n2;
            } else {
                middle = n2;
                highest = n1;
            }
        }
        
        //isTriangle
        if (highest<middle+lowest){
            System.out.println("It is a Triangle");
            System.out.println("----------------");
            //equi triangle
            if (n1 == n2 && n2 == n3) {
                System.out.println("It is an Equilateral Triangle");
            } 
            //isoceles triangle
            else if (n1==n2 || n2==n3 || n3==n1) {
                System.out.println("It is an Isoceles Triangle");
            }
            //scalene triangle
            else {
                System.out.println("It is a Scalene Triangle");
            }
        } else {
            System.out.println("It is not a Triangle");
        }

    }

}
