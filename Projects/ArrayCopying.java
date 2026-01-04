/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: ArrayCopying.java
    Date: Feb 7, 2025
 Purpose: 
  Period: 1AC    Sauce Code: 17
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class ArrayCopying {

    static final char ur = '\u2557';
    static final char ul = '\u2554';
    static final char top = '\u2550';
    static final char side = '\u2551';
    static final char sideTL = '\u2560';
    static final char sideRL = '\u2563';
    static final char bl = '\u255A';
    static final char br = '\u255D';
    static final char one = '\u2776';
    static final char two = '\u2777';
    static final char thr = '\u2778';
    static final char fou = '\u2779';
    static final char fiv = '\u277A';
    static final char six = '\u277B';
    static final char sev = '\u277C';
    static final char eig = '\u277D';

    //----------------------------------------------------------------
    //---------------- G L O B A L  V A R I A B L E S ------------
    //----------------------------------------------------------------
    final int SIZE = 15;
    Scanner input = new Scanner(System.in);
    String[] tryList = new String[SIZE];
    String[] tried = new String[SIZE];
    String[] no = new String[SIZE];
    int tryNum = 0;
    int triedNum = 0;
    int noNum = 0;

    public static void main(String[] args) {
        ArrayCopying es = new ArrayCopying();  //invoke constructor
    }

    /**
     *
     * @param text give me a text expression
     * @param totalLength total length of String to be filled
     * @return a String of spaces to "pad" the region where len =
     * total.len-text.len
     */
    public String padding(String text, int totalLength) {
        int difference = totalLength - text.length();
        if (difference > 0) {

            for (int i = 0; i < difference; i++) {
                text += " ";
            }
        }
        return text;
    }

    public ArrayCopying() {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        System.setOut(out);
        menu();
    }

    public void menu() {

        while (true) {
            Date now = new Date();
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //_________________________________________");
            System.out.println(ur);
            System.out.println("\t\t" + side + "     ***    Array Copying Menu    ***    " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //_________________________________________
            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        " + one + " = Display Lists                " + side);
            System.out.println("\t\t" + side + "        " + two + " = Move from First List to 2nd  " + side);
            System.out.println("\t\t" + side + "        " + thr + " = Move from First List to 3rd  " + side);
            System.out.println("\t\t" + side + "        " + fou + " = Consolidate First List       " + side);
            System.out.println("\t\t" + side + "        " + fiv + " = Initialize                   " + side);
            System.out.println("\t\t" + side + "        " + six + " = Clear Tried List             " + side);
            System.out.println("\t\t" + side + "        " + sev + " = Add to Try List              " + side);
            System.out.println("\t\t" + side + "        " + eig + " = Exit                         " + side);
            System.out.println("\t\t" + side + "  Your Selection?                        " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //+"_________________________________________
            System.out.println(br);

            int choice = input.nextInt();
            switch (choice) {
                case 1 -> display(); //done
                case 2 -> moveToTried(); //done
                case 3 -> moveToNo(); //done
                case 4 -> consolidate();
                case 5 -> initialize(); //done
                case 6 -> clearTried(); //done
                case 7 -> addTryList(); //done
                case 8 -> System.exit(0); //easy, done
                default -> System.exit(0);
            }
        }
    }

    //done successfully, run and checked
    public void display() {
        System.out.println("\tInterested----------Tried----------------Not going there!-----");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + "\t");

            if (tryList[i] == null || tryList[i].equals("")) {
                System.out.print(padding("{EMPTY}", 20));
            } else {
                System.out.print(padding(tryList[i], 20));
            }

            if (tried[i] == null || tried[i].equals("")) {
                System.out.print(padding("{EMPTY}", 20));
            } else {
                System.out.print(padding(tried[i], 20));
            }
            if (no[i] == null || no[i].equals("")) {
                System.out.print(padding("{EMPTY}", 20));
            } else {
                System.out.print(padding(no[i], 20));
            }
            System.out.println("");
        }
    }

    //done successfully, run and checked
    public void moveToTried() {
        System.out.println("Starting with which item?");
        int start = input.nextInt();
        System.out.println("Ending with which item?");
        int end = input.nextInt();

        for (int i = start; i < end+1; i++) {
            for (int j = 0; j < 15; j++) {
                if (tried[j] == null || tried[j].equals("")) {
                    tried [j] = tryList [i];
                    tryList [i] = null;
                }
            }
        }
    }

    //done successfully, run and checked
    public void moveToNo() {
        System.out.println("Starting with which item?");
        int start = input.nextInt();
        System.out.println("Ending with which item?");
        int end = input.nextInt();
        for (int i = start; i < end+1; i++) {
            for (int j = 0; j < 15; j++) {
                if (no[j] == null || no[j].equals("")) {
                    no [j] = tryList [i];
                    tryList [i] = null;
                }
            }
        }
    }

    public void consolidate() {
        
       ArrayList<String> cTryList = new ArrayList<>();
       ArrayList<String> cTried = new ArrayList<>();
       ArrayList<String> cNo = new ArrayList<>();
       
       //move values from original lists to arraylists
       for (int i = 0; i < 15; i++) {
           if (tryList[i] != null) {
               cTryList.add(tryList[i]);
           }
       }
       
       for (int i = 0; i < 15; i++) {
           if (tried[i] != null) {
               cTried.add(tried[i]);
           }
       }
       
       for (int i = 0; i < 15; i++) {
           if (no[i] != null) {
               cNo.add(no[i]);
           }
       }
       
       //empty array lists
       for (int i = 0; i < 15; i++) {
           tryList[i] = null;
           tried[i] = null;
           no[i] = null;
       }
       
       //add things back to the original lists
       for (int i = 0; i < cTryList.size(); i++) {
           tryList[i] = cTryList.get(i);
       }
       
       for (int i = 0; i < cTried.size(); i++) {
           tried[i] = cTried.get(i);
       }
       
       for (int i = 0; i < cNo.size(); i++) {
           no[i] = cNo.get(i);
       }
        
        
    }

    //done succcessfully, run and checked
    public void initialize() {
        tryList = new String[]{"Fish Eyes", "Frog Legs", "Alligator", "Sushi", "Buffalo",
            "Cow Tongue", "Shark", "Scrapple", "Cheese Steak", "Seaweed",
            "Vegeratian Korma", "Deep Fried Oreo", "ChickBacRanch Pizza", "Caviar", ""};

        tried = new String[]{"Rice and Beans", "Liver",
            "Paella", "Chicken", "Pizza", "", "", "", "", "", "", "", "", "", "", "", "", ""};

        no = new String[SIZE];
        tryNum = 14;
        triedNum = 5;
        noNum = 0;

    }

    //done successfully, run and checked
    public void clearTried() {
        for (int i = 0; i < 15; i++) {
            tried[i] = null;
        }
    }

    //done successfully, run and checked
    public void addTryList() {
        System.out.println("Please consolidate first");
        System.out.println("OK, what food to add");
        input.skip("\n");
        String word = input.nextLine();

        for (int i = 0; i < 15; i++) {
            if (tryList[i] == null || tryList[i].equals("")) {
                tryList[i] = word;
                break;
                        
            }

        }

    }

}
