/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Moosk.java
    Date: Dec 07, 2024
 Purpose: class that brings all the other classes together
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

import java.text.DecimalFormat;
import java.util.Date;
import java.util.Scanner;

public class Moosk {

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
    static final char nin = '\u277E';

    public static void main(String[] args) {
        Moosk es = new Moosk();  //invoke constructor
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

    public Moosk() {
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
            System.out.println("\t\t" + side + "        OO Practice Main Menu            " + side);
            System.out.println("\t\t" + side + "  $@$ OO is Delicious and Nutritious $@$ " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //_________________________________________
            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        " + one + " = Car Example                  " + side);
            System.out.println("\t\t" + side + "        " + two + " = Student Example              " + side);
            System.out.println("\t\t" + side + "        " + thr + " = Planet Example               " + side);
            System.out.println("\t\t" + side + "        " + fou + " = Bank Account Example         " + side);
            System.out.println("\t\t" + side + "        " + fiv + " = Enhanced Car Example         " + side);
            System.out.println("\t\t" + side + "        " + six + " = Enhanced Student Example     " + side);
            System.out.println("\t\t" + side + "        " + sev + " = Enhanced Planet Example      " + side);
            System.out.println("\t\t" + side + "        " + eig + " = Enhanced Bank Account Example" + side);
            System.out.println("\t\t" + side + "        " + nin + " = Exit                         " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //+"_________________________________________
            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 ->
                    carModule();
                case 2 ->
                    studentModule();
                case 3 ->
                    planetModule();
                case 4 ->
                    bankAccountModule();
                case 5 ->
                    carModuleWithMods();
                case 6 ->
                    studentModuleWithMods();
                case 7 ->
                    planetModuleWithMods();
                case 8 ->
                    bankAccountModuleWithMods();
                case 9 ->
                    System.exit(0);
                default -> {
                    System.out.println("Invalid Input!");
                }
            }
        }
    }

    //  C A R  E X A M P L E
    public void carModule() {
        Car c1 = new Car(41);
        c1.setModel("Honda Accord");
        Car c2 = new Car(33);
        c2.setModel("Subaru Forester");
        Car c3 = new Car(39);
        c3.setModel("Toyota Camry");
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.println("\t\t" + side + "  ______________________________________ " + side);
            System.out.println("\t\t" + side + "             C A R     M E N U           " + side);
            System.out.println("\t\t" + side + "  ______________________________________ " + side);

            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Cars                 " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Car             " + side);
            System.out.println("\t\t" + side + "        3 = Fill Up                      " + side);
            System.out.println("\t\t" + side + "        4 = Drive                        " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("_____________Display Cars____________");
                    System.out.println("Name\t\t\t\tMPG\t\tGas in Tank");
                    System.out.println("-----\t\t\t\t---\t\t-----------");
                    System.out.println(c1.getModel() + "\t\t\t" + c1.getMPG() + "\t\t" + c1.getFuel());
                    System.out.println(c2.getModel() + "\t\t\t" + c2.getMPG() + "\t\t" + c2.getFuel());
                    System.out.println(c3.getModel() + "\t\t\t" + c3.getMPG() + "\t\t" + c3.getFuel());
                }
                case 2 -> {
                    System.out.println("_____________Recreate Car____________");
                    System.out.println("Which car? 1 2 or 3:");
                    int which = input.nextInt();

                    switch (which) {
                        case 1 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c1.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c1.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c1.addGas(input.nextInt());
                            System.out.println("");
                        }
                        case 2 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c2.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c2.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c2.addGas(input.nextInt());
                            System.out.println("");
                        }
                        case 3 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c3.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c3.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c3.addGas(input.nextInt());
                            System.out.println("");
                        }
                        default ->
                            System.out.println("Non existent car");
                    }

                    //print out updates
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    System.out.println("Car " + which + " Updated");
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }
                case 3 -> {
                    System.out.println("_____________Fill Up____________");

                    System.out.println("Which car? 1 2 or 3:");
                    int whichOne = input.nextInt();
                    //Adding Gas
                    System.out.println("How much gas do you want to add?");
                    int gas = input.nextInt();
                    switch (whichOne) {
                        case 1 -> {
                            c1.addGas(gas);
                        }
                        case 2 -> {
                            c2.addGas(gas);
                        }
                        case 3 -> {
                            c3.addGas(gas);
                        }
                        default ->
                            System.out.println("Non existent car");
                    }

                    //print out updates
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    System.out.println("Car " + whichOne + " Added " + gas + " gallons!");
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }

                case 4 -> {
                    System.out.println("DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE");
                    System.out.println("DRIVE##____________Drive Car____________##DRIVE");
                    System.out.println("DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE#DRIVE");
                    System.out.println("Which car? 1 2 or 3:");
                    int wh = input.nextInt();

                    //Drive
                    System.out.println("How many miles do you want to drive?");
                    int f = input.nextInt();
                    switch (wh) {
                        case 1 ->
                            c1.drive(f);
                        case 2 ->
                            c2.drive(f);
                        case 3 ->
                            c3.drive(f);
                        default ->
                            System.out.println("Non existent car");
                    }

                    //print out updates
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    System.out.println("Car " + wh + " Drove " + f + " Miles");
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }
                case 5 -> {
                    break;
                }
                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void carModuleWithMods() {
        //Declare some Cars
        Car c1 = new Car(41);
        c1.setModel("Honda Accord");
        Car c2 = new Car(33);
        c2.setModel("Subaru Forester");
        Car c3 = new Car(39);
        c3.setModel("Toyota Camry");

        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //_________________________________________
            System.out.println(ur);
            System.out.println("\t\t" + side + "  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ " + side);
            System.out.println("\t\t" + side + "    C A R  M E N U  W I T H  M O D S     " + side);
            System.out.println("\t\t" + side + "  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ " + side);
            System.out.println("\t\t" + side + "  Total Number of Cars: " + Car.totalCars + side);
            System.out.println("\t\t" + side + "  Total Number of Miles Driven: " + Car.totalMiles + side);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //_________________________________________
            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Cars                 " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Car             " + side);
            System.out.println("\t\t" + side + "        3 = Fill Up                      " + side);
            System.out.println("\t\t" + side + "        4 = Drive                        " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }
            //+"_________________________________________
            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("_____________Display Cars____________");
                    System.out.println("Name\t\t\t\tMPG\t\tGas in Tank");
                    System.out.println("-----\t\t\t\t---\t\t-----------");
                    System.out.println(c1.toString());
                    System.out.println(c2.toString());
                    System.out.println(c3.toString());
                }
                case 2 -> {
                    System.out.println("_____________Recreate Car____________");
                    System.out.println("Which car? 1 2 or 3:");
                    int which = input.nextInt();

                    switch (which) {
                        case 1 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c1.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c1.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c1.addGas(input.nextInt());
                            System.out.println("");
                        }
                        case 2 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c2.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c2.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c2.addGas(input.nextInt());
                            System.out.println("");
                        }
                        case 3 -> {
                            input.nextLine();
                            System.out.println("Car Name?");
                            c3.setModel(input.nextLine());
                            System.out.println("Car MPG?");
                            c3.setMPG(input.nextInt());
                            System.out.println("How much fuel do you want to add?");
                            c3.addGas(input.nextInt());
                            System.out.println("");
                        }
                        default ->
                            System.out.println("Non existent car");
                    }

                    //print out updates
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    System.out.println("Car " + which + " Updated");
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }
                case 3 -> {
                    System.out.println("_____________Fill Up____________");

                    System.out.println("Which car? 1 2 or 3:");
                    int whichOne = input.nextInt();
                    //Adding Gas
                    System.out.println("How much gas do you want to add?");
                    int gas = input.nextInt();
                    switch (whichOne) {
                        case 1 -> {
                            c1.addGas(gas);
                        }
                        case 2 -> {
                            c2.addGas(gas);
                        }
                        case 3 -> {
                            c3.addGas(gas);
                        }
                        default ->
                            System.out.println("Non existent car");
                    }

                    //print out updates
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    System.out.println("Car " + whichOne + " Added " + gas + " gallons!");
                    System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                }
                case 5 -> {
                    break;
                }
                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    //  S T U D E N T    E X A M P L E
    public void studentModule() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare some Students
        Student s1 = new Student("Simona Sumner");
        Student s2 = new Student("Masuma Colson");
        Student s3 = new Student("Irena Imai");

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    S T U D E N T     M E N U            " + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Students             " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Student         " + side);
            System.out.println("\t\t" + side + "        3 = Add Quiz Grade               " + side);
            System.out.println("\t\t" + side + "        4 = Clear Grades                 " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Students");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\t\tQuizzes\t\tAverage");
                    System.out.println("----\t\t\t----\t\t---------");
                    //display students
                    System.out.println(s1.getName() + "\t\t\t" + s1.getNumOfQuiz() + "\t\t" + s1.getAverageScore());
                    System.out.println(s2.getName() + "\t\t\t" + s2.getNumOfQuiz() + "\t\t" + s2.getAverageScore());
                    System.out.println(s3.getName() + "\t\t\t" + s3.getNumOfQuiz() + "\t\t" + s3.getAverageScore());
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate Student____________");
                    System.out.println("Which student? 1 2 or 3:");
                    int which = input.nextInt();
                    //change student name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            s1.setName(input.nextLine());
                        case 2 ->
                            s2.setName(input.nextLine());
                        case 3 ->
                            s3.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing student");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Student " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Quiz %^%^%^%^%^");
                    System.out.println("Which student? 1 2 or 3:");
                    int whichOne = input.nextInt();

                    while (true) {
                        //add quizzes to student selected above
                        System.out.println("Enter Quiz Grade, -1 to Quit");
                        int score = input.nextInt();
                        if (score == -1) {
                            break;
                        } else {
                            switch (whichOne) {
                                case 1 ->
                                    s1.addQuiz(score);
                                case 2 ->
                                    s2.addQuiz(score);
                                case 3 ->
                                    s3.addQuiz(score);
                                default ->
                                    System.out.println("Not an existing student");
                            }

                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                            System.out.println("Student " + whichOne + " added quiz" + score);
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                        }
                    }
                }
                case 4 -> {
                    System.out.println("============Clear Student===========");
                    System.out.println("Which student? 1 2 or 3:");
                    int whichStu = input.nextInt();
                    switch (whichStu) {
                        case 1 ->
                            s1.clear();
                        case 2 ->
                            s2.clear();
                        case 3 ->
                            s3.clear();
                        default ->
                            System.out.println("Not an existing student");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Student " + whichStu + " cleared");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void studentModuleWithMods() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare some Students
        Student s1 = new Student("Simona Sumner");
        Student s2 = new Student("Masuma Colson");
        Student s3 = new Student("Irena Imai");

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    S T U D E N T     M E N U            " + side);
            System.out.println("\t\t" + side + "  Total Quiz Points: " + Student.totalPoints + side);
            System.out.println("\t\t" + side + "  Total Quizzes: " + Student.totQuizzes + side);
            System.out.println("\t\t" + side + "  Class Average: " + (Student.totalPoints / Student.totQuizzes) + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Students             " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Student         " + side);
            System.out.println("\t\t" + side + "        3 = Add Quiz Grade               " + side);
            System.out.println("\t\t" + side + "        4 = Clear Grades                 " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Students");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\t\tQuizzes\t\tAverage");
                    System.out.println("----\t\t\t----\t\t---------");
                    //display students
                    System.out.println(s1.toString());
                    System.out.println(s2.toString());
                    System.out.println(s3.toString());
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate Student____________");
                    System.out.println("Which student? 1 2 or 3:");
                    int which = input.nextInt();
                    //change student name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            s1.setName(input.nextLine());
                        case 2 ->
                            s2.setName(input.nextLine());
                        case 3 ->
                            s3.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing student");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Student " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Quiz %^%^%^%^%^");
                    System.out.println("Which student? 1 2 or 3:");
                    int whichOne = input.nextInt();

                    while (true) {
                        //add quizzes to student selected above
                        System.out.println("Enter Quiz Grade, -1 to Quit");
                        int score = input.nextInt();
                        if (score == -1) {
                            break;
                        } else {
                            switch (whichOne) {
                                case 1 ->
                                    s1.addQuiz(score);
                                case 2 ->
                                    s2.addQuiz(score);
                                case 3 ->
                                    s3.addQuiz(score);
                                default ->
                                    System.out.println("Not an existing student");
                            }

                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                            System.out.println("Student " + whichOne + " added quiz" + score);
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                        }
                    }
                }
                case 4 -> {
                    System.out.println("============Clear Student===========");
                    System.out.println("Which student? 1 2 or 3:");
                    int whichStu = input.nextInt();
                    switch (whichStu) {
                        case 1 ->
                            s1.clear();
                        case 2 ->
                            s2.clear();
                        case 3 ->
                            s3.clear();
                        default ->
                            System.out.println("Not an existing student");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Student " + whichStu + " cleared");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void planetModule() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare the Planets
        Planet p1 = new Planet("Mercury", 88);
        Planet p2 = new Planet("Venus", 225);
        Planet p3 = new Planet("Earth", 365);
        Planet p4 = new Planet("Mars", 687);
        Planet p5 = new Planet("Jupiter", 4333);
        Planet p6 = new Planet("Saturn", 10759);
        Planet p7 = new Planet("Uranus", 30687);
        Planet p8 = new Planet("Neptune", 60190);

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    P L A N E T     M E N U            " + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Planets              " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Planet          " + side);
            System.out.println("\t\t" + side + "        3 = Add Days for Orbiting        " + side);
            System.out.println("\t\t" + side + "        4 = Clear Progress               " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Planets");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\t\tRotation\t\tDays In Next");
                    System.out.println("----\t\t\t--------\t\t-------------");
                    //display planets
                    System.out.println(p1.getName() + "\t\t\t" + p1.getNumOrbits() + "\t\t" + p1.getDaysTowardNext());
                    System.out.println(p2.getName() + "\t\t\t" + p2.getNumOrbits() + "\t\t" + p2.getDaysTowardNext());
                    System.out.println(p3.getName() + "\t\t\t" + p3.getNumOrbits() + "\t\t" + p3.getDaysTowardNext());
                    System.out.println(p4.getName() + "\t\t\t" + p4.getNumOrbits() + "\t\t" + p4.getDaysTowardNext());
                    System.out.println(p5.getName() + "\t\t\t" + p5.getNumOrbits() + "\t\t" + p5.getDaysTowardNext());
                    System.out.println(p6.getName() + "\t\t\t" + p6.getNumOrbits() + "\t\t" + p6.getDaysTowardNext());
                    System.out.println(p7.getName() + "\t\t\t" + p7.getNumOrbits() + "\t\t" + p7.getDaysTowardNext());
                    System.out.println(p8.getName() + "\t\t\t" + p8.getNumOrbits() + "\t\t" + p8.getDaysTowardNext());

                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate Planet____________");
                    System.out.println("Which planet? 1 - 8:");
                    int which = input.nextInt();
                    //change student name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            p1.setName(input.nextLine());
                        case 2 ->
                            p2.setName(input.nextLine());
                        case 3 ->
                            p3.setName(input.nextLine());
                        case 4 ->
                            p4.setName(input.nextLine());
                        case 5 ->
                            p5.setName(input.nextLine());
                        case 6 ->
                            p6.setName(input.nextLine());
                        case 7 ->
                            p7.setName(input.nextLine());
                        case 8 ->
                            p8.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing planet");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Planet " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Days for Orbiting %^%^%^%^%^");
                    System.out.println("Which Planet? 1 - 8:");
                    int whichOne = input.nextInt();
                    System.out.println("How many days do you want to add?");
                    int days = input.nextInt();
                    switch (whichOne) {
                        case 1 ->
                            p1.addDays(days);
                        case 2 ->
                            p2.addDays(days);
                        case 3 ->
                            p3.addDays(days);
                        case 4 ->
                            p4.addDays(days);
                        case 5 ->
                            p5.addDays(days);
                        case 6 ->
                            p6.addDays(days);
                        case 7 ->
                            p7.addDays(days);
                        case 8 ->
                            p8.addDays(days);
                        default ->
                            System.out.println("Not an existing planet");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Planet " + whichOne + " added " + days + " days");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }
                case 4 -> {
                    System.out.println("============Clear Student===========");
                    System.out.println("Which planet? 1 - 8:");
                    int whichPla = input.nextInt();
                    switch (whichPla) {
                        case 1 ->
                            p1.clear();
                        case 2 ->
                            p2.clear();
                        case 3 ->
                            p3.clear();
                        case 4 ->
                            p4.clear();
                        case 5 ->
                            p5.clear();
                        case 6 ->
                            p6.clear();
                        case 7 ->
                            p7.clear();
                        case 8 ->
                            p8.clear();
                        default ->
                            System.out.println("Not an existing planet");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Planet " + whichPla + " cleared");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void planetModuleWithMods() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare the Planets
        Planet p1 = new Planet("Mercury", 88);
        Planet p2 = new Planet("Venus", 225);
        Planet p3 = new Planet("Earth", 365);
        Planet p4 = new Planet("Mars", 687);
        Planet p5 = new Planet("Jupiter", 4333);
        Planet p6 = new Planet("Saturn", 10759);
        Planet p7 = new Planet("Uranus", 30687);
        Planet p8 = new Planet("Neptune", 60190);

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    P L A N E T     M E N U            " + side);
            System.out.println("\t\t" + side + "    Days Passed: " + Planet.daysPassed + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Planets              " + side);
            System.out.println("\t\t" + side + "        2 = Recreate one Planet          " + side);
            System.out.println("\t\t" + side + "        3 = Add Days for Orbiting        " + side);
            System.out.println("\t\t" + side + "        4 = Clear Progress               " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                 " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                 " + side);
            System.out.println("\t\t" + side + "                                         " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Planets");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\tRotation\t\tDays In Next");
                    System.out.println("----\t\t--------\t\t-------------");
                    //display planets
                    System.out.println(p1.toString());
                    System.out.println(p2.toString());
                    System.out.println(p3.toString());
                    System.out.println(p4.toString());
                    System.out.println(p5.toString());
                    System.out.println(p6.toString());
                    System.out.println(p7.toString());
                    System.out.println(p8.toString());

                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate Planet____________");
                    System.out.println("Which planet? 1 - 8:");
                    int which = input.nextInt();
                    //change student name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            p1.setName(input.nextLine());
                        case 2 ->
                            p2.setName(input.nextLine());
                        case 3 ->
                            p3.setName(input.nextLine());
                        case 4 ->
                            p4.setName(input.nextLine());
                        case 5 ->
                            p5.setName(input.nextLine());
                        case 6 ->
                            p6.setName(input.nextLine());
                        case 7 ->
                            p7.setName(input.nextLine());
                        case 8 ->
                            p8.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing planet");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Planet " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Days for Orbiting %^%^%^%^%^");
                    System.out.println("How many days do you want to add?");
                    int days = input.nextInt();
                    Planet.daysPassed += days;
                    p1.addDays(days);
                    p2.addDays(days);
                    p3.addDays(days);
                    p4.addDays(days);
                    p5.addDays(days);
                    p6.addDays(days);
                    p7.addDays(days);
                    p8.addDays(days);

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Added " + days + " days");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }
                case 4 -> {
                    System.out.println("============Clear Student===========");
                    System.out.println("Which planet? 1 - 8:");
                    int whichPla = input.nextInt();
                    switch (whichPla) {
                        case 1 ->
                            p1.clear();
                        case 2 ->
                            p2.clear();
                        case 3 ->
                            p3.clear();
                        case 4 ->
                            p4.clear();
                        case 5 ->
                            p5.clear();
                        case 6 ->
                            p6.clear();
                        case 7 ->
                            p7.clear();
                        case 8 ->
                            p8.clear();
                        default ->
                            System.out.println("Not an existing planet");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                    System.out.println("Planet " + whichPla + " cleared");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-");
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void bankAccountModule() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare the accounts
        BankAccount b1 = new BankAccount("Stella");
        BankAccount b2 = new BankAccount("Nisha");
        BankAccount b3 = new BankAccount("Allison");

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    A C C O U N T     M E N U            " + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Accounts              " + side);
            System.out.println("\t\t" + side + "        2 = Recreate an Account           " + side);
            System.out.println("\t\t" + side + "        3 = Add money to account          " + side);
            System.out.println("\t\t" + side + "        4 = Compute and add Interest      " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                  " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                  " + side);
            System.out.println("\t\t" + side + "                                          " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Accounts");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\t\tBalance\t\tInterest");
                    System.out.println("----\t\t\t--------\t\t-------------");
                    //display planets
                    System.out.println(b1.getName() + "\t\t\t" + b1.getBalance() + "\t\t" + b1.getInterest());
                    System.out.println(b2.getName() + "\t\t\t" + b2.getBalance() + "\t\t" + b2.getInterest());
                    System.out.println(b3.getName() + "\t\t\t" + b3.getBalance() + "\t\t" + b3.getInterest());

                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate an Account____________");
                    System.out.println("Which account? 1 2 or 3:");
                    int which = input.nextInt();
                    //change student name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            b1.setName(input.nextLine());
                        case 2 ->
                            b2.setName(input.nextLine());
                        case 3 ->
                            b3.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing account");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Account " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Money to Account %^%^%^%^%^");
                    System.out.println("Which Account? 1 2 or 3:");
                    int whichOne = input.nextInt();
                    System.out.println("How much do you want to add?");
                    int amount = input.nextInt();
                    switch (whichOne) {
                        case 1 ->
                            b1.addMoney(amount);
                        case 2 ->
                            b2.addMoney(amount);
                        case 3 ->
                            b2.addMoney(amount);
                        default ->
                            System.out.println("Not an existing Account");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                    System.out.println("Account " + whichOne + " added $" + amount);
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                }
                case 4 -> {
                    System.out.println("============Compute and Add Interest===========");
                    System.out.println("Which Account? 1 2 or 3:");
                    int whichPla = input.nextInt();
                    System.out.println("What is the interest rate? Percent as an Integer");
                    int rate = input.nextInt();
                    switch (whichPla) {
                        case 1 ->
                            b1.computeInterest(rate);
                        case 2 ->
                            b2.computeInterest(rate);
                        case 3 ->
                            b3.computeInterest(rate);
                        default ->
                            System.out.println("Not an existing account");
                    }

                    //print out updates
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                    System.out.println("Account " + whichPla + " interest computed and added");
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }

    public void bankAccountModuleWithMods() {
        DecimalFormat df = new DecimalFormat("###,###,###");
        //Declare the accounts
        BankAccount b1 = new BankAccount("Stella");
        BankAccount b2 = new BankAccount("Nisha");
        BankAccount b3 = new BankAccount("Allison");

        char menuBox = '\u2660';
        while (true) {
            System.out.print("\t\t" + ul);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(ur);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.println("\t\t" + side + "    A C C O U N T     M E N U            " + side);
            System.out.println("\t\t" + side + "    Number of Users: " + BankAccount.numUsers + side);
            System.out.println("\t\t" + side + "    Total Amount in Accounts: " + BankAccount.totalMoney + side);
            System.out.print("\t\t" + side + "  ");
            for (int i = 0; i < 38; i++) {
                System.out.print(menuBox);
            }
            System.out.println(" " + side);
            System.out.print("\t\t" + sideTL);

            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(sideRL);
            System.out.println("\t\t" + side + "        1 = Display Accounts              " + side);
            System.out.println("\t\t" + side + "        2 = Recreate an Account           " + side);
            System.out.println("\t\t" + side + "        3 = Add money to account          " + side);
            System.out.println("\t\t" + side + "        4 = Compute and add Interest      " + side);
            System.out.println("\t\t" + side + "        5 = Exit to Main                  " + side);
            System.out.println("\t\t" + side + "        6 = Exit Program                  " + side);
            System.out.println("\t\t" + side + "                                          " + side);
            System.out.print("\t\t" + bl);
            for (int i = 0; i < 41; i++) {
                System.out.print(top);
            }

            System.out.println(br);
            System.out.println("\t\tYour Selection?");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();
            switch (choice) {
                case 1 -> {
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");

                    System.out.println("                 Display Accounts");
                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                    System.out.println("Name\t\t\tBalance\t\tInterest");
                    System.out.println("----\t\t\t--------\t\t-------------");
                    //display accounts
                    System.out.println(b1.toString());
                    System.out.println(b2.toString());
                    System.out.println(b3.toString());

                    for (int i = 0; i < 50; i++) {
                        if (i % 2 == 0) {
                            System.out.print("\u263A");
                        } else {
                            System.out.print("\u263B");
                        }
                    }
                    System.out.println("");
                }
                case 2 -> {
                    for (int i = 0; i < 45; i++) {

                        System.out.print("\u2206");

                    }
                    System.out.println("_____________Recreate an Account____________");
                    System.out.println("Which account? 1 2 or 3:");
                    int which = input.nextInt();
                    //change account holders name
                    input.nextLine();
                    System.out.println("What is the Name?");
                    switch (which) {
                        case 1 ->
                            b1.setName(input.nextLine());
                        case 2 ->
                            b2.setName(input.nextLine());
                        case 3 ->
                            b3.setName(input.nextLine());
                        default ->
                            System.out.println("Not an existing account");
                    }

                    //print out updates
                    System.out.println("((((((((((((()))))))))))))))))");
                    System.out.println("Account " + which + " Updated");
                    System.out.println("((((((((((((()))))))))))))))))");
                }

                case 3 -> {
                    System.out.println("%^%^%^%^%^ Add Money to Account %^%^%^%^%^");
                    System.out.println("Which Account? 1 2 or 3:");
                    int whichOne = input.nextInt();
                    int amount;
                    switch (whichOne) {
                        case 1 -> {
                            System.out.println("How much do you want to add?");
                            amount = input.nextInt();
                            b1.addMoney(amount);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichOne + " added $" + amount);
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                        }
                        case 2 -> {
                            System.out.println("How much do you want to add?");
                            amount = input.nextInt();
                            b2.addMoney(amount);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichOne + " added $" + amount);
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                        }
                        case 3 -> {
                            System.out.println("How much do you want to add?");
                            amount = input.nextInt();
                            b2.addMoney(amount);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichOne + " added $" + amount);
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                        }
                        default -> {
                            System.out.println("Not an existing Account");
                            break;
                        }
                    }
                }
                case 4 -> {
                    System.out.println("============Compute and Add Interest===========");
                    System.out.println("Which Account? 1 2 or 3:");
                    int whichPla = input.nextInt();
                    switch (whichPla) {
                        case 1 -> {

                            System.out.println("What is the interest rate? Percent as an Integer");
                            int rate = input.nextInt();
                            b1.computeInterest(rate);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichPla + " interest computed and added");
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");

                        }
                        case 2 -> {

                            System.out.println("What is the interest rate? Percent as an Integer");
                            int rate = input.nextInt();
                            b2.computeInterest(rate);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichPla + " interest computed and added");
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                        }
                        case 3 -> {

                            System.out.println("What is the interest rate? Percent as an Integer");
                            int rate = input.nextInt();
                            b3.computeInterest(rate);
                            //print out updates
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                            System.out.println("Account " + whichPla + " interest computed and added");
                            System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                        }
                        default ->
                            System.out.println("Not an existing account");
                    }
                }

                case 5 -> {
                    break;
                }

                case 6 ->
                    System.exit(0);
            }
            if (choice == 5) {
                break;
            }
        }
    }
}
