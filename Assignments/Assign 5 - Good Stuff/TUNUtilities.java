/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: TUNUtilities.java
    Date: Oct 22, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class TUNUtilities {

    public static void outputSquareRoots() {
        for (int i = 0; i < 100; i++) { //run 100 times
            System.out.println(i + "\t" + Math.sqrt(i)); //print every value, a 100 of them
        }
    }

    public static void outputBox(String message) {
        char[] chars = message.toCharArray(); //sends the message into an array of chars
        int length = chars.length; //gets length of char array, used to determine the number of spaces

        if (length > 20) { //checks if length is more than 20
            for (int i = 0; i < 26; i++) { //20 characters + 2 spaces + 2 extra @ on either side
                System.out.print("@");
            }
            System.out.println(""); //prints another line
            System.out.print("@@"); //starts line with @@
            for (int i = 0; i < 22; i++) { //prints the 22 spaces = 26-4
                System.out.print(" ");
            }
            System.out.println("@@"); //ends line with @@ and goes to new line
            System.out.print("@@ "); //starts line with @@ and space
            message = message.substring(0, 20); //cuts the message to only 20 chars
            System.out.print(message); //prints it out
            System.out.print(" @@");//ends line with space and @@
            System.out.println(""); //prints new line
            System.out.print("@@"); //starts line with @@
            for (int i = 0; i < 22; i++) { //prints out 22 spaces = 26-4
                System.out.print(" ");
            }
            System.out.println("@@"); //ends line with @@ and goes to next line
            for (int i = 0; i < 26; i++) { //prints out 26 @ and ends box
                System.out.print("@");
            }
            System.out.println(""); //next line
            System.out.println("");
        } else if (length < 1) {
            System.out.println("Invalid Input!"); //gives error when there is no message
        } else {
            for (int i = 0; i < length + 6; i++) { //prints out @ according to the size of the message
                System.out.print("@"); 
            }
            System.out.println(""); //next line
            System.out.print("@@"); //starts line with @@
            for (int i = 0; i < length + 2; i++) { //prints out spaces according to the size of the message
                System.out.print(" ");
            }
            System.out.println("@@"); //ends line with @@ and goes to next line
            System.out.print("@@ "); //starts line with @@ and space
            System.out.print(message); //prints out message
            System.out.println(" @@"); //ends line with space and @@ and goes to next line
            System.out.print("@@"); //starts line with @@
            for (int i = 0; i < length + 2; i++) { //prints spaces according to the size of the message
                System.out.print(" ");
            }
            System.out.println("@@"); //ends line with @@ and goes to next line
            for (int i = 0; i < length + 6; i++) { //prints out @ according to the size of the message
                System.out.print("@");
            }
            System.out.println(""); //ends with new line
            System.out.println("");
        }
    }

}
