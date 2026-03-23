//package week1;
//This program is a simple student management system that allows users to input student names and their marks for three subjects. It calculates the total, average, and assigns a grade based on the average marks. The program continues to accept student data until the user decides to stop by entering "no".
import java.util.Scanner;

public class P9MiniProject {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String continueChoice;

    System.out.println("Student Report: ");
    String report = input.nextLine();

    do{

      System.out.println("Enter student name: ");
      String name = input.nextLine();

      System.out.println("Enter COMP214  marks: ");
      int marks1 = input.nextInt();

      System.out.println("Enter BICT 211 marks: ");
      int marks2 = input.nextInt();

      System.out.print("Enter COMP 213 marks: ");
      int marks3 =input.nextInt();

      if(marks3 <0 || marks3 > 100){
        System.out.println("Invalid marks! Please enter between 0 and 100.");
        
      }

      int total = marks1 + marks2 + marks3;
      double average = total / 3.0;
      //Grade calculation
      System.out.println("Total: "+total);
      System.out.println("Average: "+average);
      input.nextLine();

      if(average >= 80){
        System.out.println("Grade: A");
        System.out.println("Comment: Excellent performance!");
      } else if(average >=60){
        System.out.println("Grade: B");
        System.out.println("Comment: Good job.");
      } else if(average>=40){
        System.out.println("Grade: C");
        System.out.println("Comment: Fair effort.");
      } else{
        System.out.println("Grade: Fail");
        System.out.println("Comment: Needs Improvement.");
      }



      System.out.println("Do you want to enter another student? (yes/no):  ");
      continueChoice = input.nextLine();

    } while
    (continueChoice.equalsIgnoreCase("yes"));


    System.out.println("Program ended.");
  }
  
}
