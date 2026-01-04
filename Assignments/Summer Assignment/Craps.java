
import java.util.Random;
import java.util.Scanner;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: Craps.java
    Date: Jul 25, 2024
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/
public class Craps {

    //global varibales: used in two or more methods
    public static int chips = 100;
    public static int wager;
    public static int die1;
    public static int die2;
    public static int total;
    public static Scanner input = new Scanner(System.in);
    public static Random r = new Random(4);

    public static void firstRoll() {
        System.out.println("Hit enter to roll the dice");
        input.nextLine();
        die1 = r.nextInt(6)+1;
        die2 = r.nextInt(6)+1;
        total = die1 + die2;
        System.out.println("You rolled a " + total);
        switch(total){
            case 7, 11 -> {
                chips += wager;
                System.out.println("-------------WIN-------------\n");
                break;
            }
            case 2, 3, 12 -> {
                chips -= wager;
                System.out.println("-------------LOSE-------------\n");
                break;
            }
            default -> {
                rolls();
            }
        }
    }

    public static void rolls() {
        int point = total;
        System.out.println("Point set \n" + point);
        while(true){
            System.out.println("Hit enter to roll the dice");
            input.nextLine();
            die1 = r.nextInt(6)+1;
            die2 = r.nextInt(6)+1;
            total = die1 + die2;
            System.out.println("You rolled a " + total);
            if (total == 7){
                chips -= wager;
                System.out.println("-------------LOSE-------------\n");
                break;
            } else if (total == point) {
                chips += wager;
                System.out.println("-------------WIN-------------\n");
                break;
            }
        }
    }

    public static void main(String[] args) {
        while (chips > 0) {
            System.out.println("You have " + chips + " chips.");
            System.out.println("How many do you want to wager?");
            wager = input.nextInt();
            if (chips - wager >= 0) {
                firstRoll();
            } else {
                System.out.println("You don't have enough chips.");
                System.out.println("Your maximum possible wager is " + chips);
            }
        }
        System.out.println("You are out of chips");
        System.out.println("Byeeee");
    }

}
