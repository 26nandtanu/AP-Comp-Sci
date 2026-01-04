/*♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪

    File: StudentTester.java
    Date: Nov 26, 2024
 Purpose: Tests the Student Class
  Author: Tanushka Nandanapalli

♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪$$$♪♪♪*/

public class StudentTester {
    public static void main(String[] args) {
        
        Student s1 = new Student("John");
        s1.addQuiz(70);
        s1.addQuiz(84);
        s1.addQuiz(100);
        System.out.println(s1.toString());
        
        System.out.println("");
        System.out.println("");
        
        Student s2 = new Student("Smith");
        s2.addQuiz(70);
        try {
            s2.addQuiz(-24); //exception thrown here since negative scores cannot be added, the quiz will be automatically ignored and the other quizzes will be counted and averaged
        } catch (IndexOutOfBoundsException e){
            System.out.println(e);
        } 
        s2.addQuiz(100);
        System.out.println(s2.toString());
        
        System.out.println("");
        System.out.println("");
        
        Student s3 = new Student("Mary");
        s3.addQuiz(70);
        s3.addQuiz(84);
        s3.addQuiz(100);
        System.out.println(s3.toString());
        
        System.out.println("Total Points: " + Student.totalPoints);
        System.out.println("Total Quizzes: " + Student.totQuizzes);
        //calculate average
        double avg = Student.totalPoints/Student.totQuizzes;
        avg = avg*100;
        avg =  (int)(avg+.5);
        avg = avg/100;
        System.out.println("Class Average: " + avg);
        
        s1.clear();
        System.out.println(s1.toString());
        s2.clear();
        System.out.println(s2.toString());
        s3.clear();
        System.out.println(s3.toString());
        
        System.out.println("Total Points: " + Student.totalPoints);
        System.out.println("Total Quizzes: " + Student.totQuizzes);
    }

}