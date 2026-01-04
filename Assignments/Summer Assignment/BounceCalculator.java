
import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: BounceCalculator.java
    Date: Aug 8, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class BounceCalculator {

    public static void main(String[] args) {
        //setup user input taker
        Scanner input = new Scanner(System.in);
        
        //variables
        double down; //start height into this
        double up;
        double index; //index of bounce
        int bounces;
        double totDistance = 0; //total distance traveled = up + down
        
        //user input
        System.out.println("Starting Height: ");
        down = input.nextDouble(); //starting height stored here since the starting height and the first down is the same
        System.out.println("Index of Bounce (.1 - .9): ");
        index = input.nextDouble(); //need to figure out how to reject values except the ones between .1 - .9
        System.out.println("Number of Bounces: ");
        bounces = input.nextInt();
        System.out.println("========================");
        
        //function
        if (index <=.9 && index >= .1) { //calculates and prints out until height is less than .001
            int i = 0;
            do {
                System.out.println("Down: " + down); 
                up = down * index;
                System.out.println("Up: " + up);
                totDistance = totDistance + down + up;
                down = up;
                i++;
                System.out.println("-----------");
            } while (down > 0.001 && i < bounces);

            System.out.println("Total Distance Travelled: " + totDistance);
        } else {
            System.out.println("Index value out of range");
        }
        
    }

}