
/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: Student.java
    Date: Nov 22, 2024
 Purpose: Managaes Student grades, allows to add quizzes and clear grades
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/
public class Student {

    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    //^^^^^^^^Static Variables^^^^^^^^^
    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    public static double totalPoints = 0; //all points from all students
    public static int totQuizzes = 0; //all quizzes from all students

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    // Instance Variables
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%
    private String name;
    private double quizScore;
    private int numOfQuizzes;

    //######################
    // Contructors
    //######################
    public Student() { //no arg constructor
        name = "";
        quizScore = 0;
        numOfQuizzes = 0;
    }

    public Student(String name) { //1 arg constructor
        this.name = name;
        quizScore = 0;
        numOfQuizzes = 0;
    }

    //***************************
    // Mutators
    //***************************
    public void setName(String name) { //changes name
        this.name = name;
    }

    public void addQuiz(int score) {
        if (score < 0) { //checks if the score entered is positive
            throw new IndexOutOfBoundsException("Grade cannot be less than 0, input grade ignored");
        } else {
            quizScore += score;
            numOfQuizzes++;

            totalPoints += score;
            totQuizzes++;
        }
    }

    public void clear() {
        totalPoints -= quizScore;
        totQuizzes -= numOfQuizzes;

        quizScore = 0;
        numOfQuizzes = 0;
    }

    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    //Accsessors
    //&&&&&&&&&&&&&&&&&&&&&&&&&&&&
    public String getName() {
        return name;
    }

    public int getNumOfQuiz() {
        return numOfQuizzes;
    }

    public double getTotalScore() {
        return quizScore;
    }

    public double getAverageScore() {
        if (numOfQuizzes == 0) { //checks if there are no quizzes inputed
            return 0;
        } else {
            double average = Math.round(quizScore / numOfQuizzes);
            return average;
        }
    }

    //toString
    public String toString() { //data compressed
        return "--------------------------\n" + name + "\nTotal Points: " + quizScore + "\nTotal Quizzes: " + numOfQuizzes + "\nAverage: " + getAverageScore() + "\n--------------------------\n";
    }
}
