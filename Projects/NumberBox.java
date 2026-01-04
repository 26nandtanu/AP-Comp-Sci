
import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: NumberBox.java
    Date: Oct 14, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class NumberBox {
    
    public static int size;
    
    public static void withStars () {
        System.out.print("+");
        for (int i = 0; i < size * 20 + 1; i++) {
            System.out.print("-");
        }
        System.out.print("+\n");
        System.out.print("|");
        for (int i = 1; i <= size; i++) {
            if (i % 2 == 0) {
                System.out.print("6*7*8*9*0*");
            } else {
                System.out.print("1*2*3*4*5*");
            }
        }
        System.out.print(" ");
        for (int i = 1; i <= size; i++) {
            if (i % 2 == 0) {
                System.out.print("0*9*8*7*6*");
            } else {
                System.out.print("5*4*3*2*1*");
            }
        }
        System.out.print("|\n");
        System.out.print("+");
        for (int i = 0; i < size * 20 + 1; i++) {
            System.out.print("-");
        }
        System.out.print("+\n");
    }
    
    public static void justNumbers () {
        System.out.print("+");
        for (int i = 0; i < size*10+1; i++) {
            System.out.print("-");
        }
        System.out.print("+\n");
        System.out.print("|");
        for (int i = 1; i <= size; i++) {
            if(i%2 == 0){
                System.out.print("67890");
            } else {
                System.out.print("12345");
            }
        }
        System.out.print(" ");
        for (int i = 1; i <= size; i++) {
            if(i%2 == 0){
                System.out.print("09876");
            } else {
                System.out.print("54321");
            }
        }
        System.out.print("|\n");
        System.out.print("+");
        for (int i = 0; i < size*10+1; i++) {
            System.out.print("-");
        }
        System.out.print("+\n");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true){
            System.out.println("Enter Size of Number Box, -1 to Quit");
            size = input.nextInt();
            
            if(size < 0){
                System.exit(0);
            } else {
                System.out.println("DO you want *'s, 1 = yes, 0 = no");
                int stars = input.nextInt();
                if(stars == 1){
                    withStars();
                } else {
                    justNumbers();
                }
            }
        }
        
    }

}
