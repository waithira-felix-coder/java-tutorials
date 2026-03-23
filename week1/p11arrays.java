//package week1;
//Has an array that stores the number of sbjects, assigns marks based on user input and the  does the summary calculations.
//public class p11arrays {
  
  //package week1;
import java.util.Scanner;

public class p11arrays {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String continueChoice;

    System.out.println("Student Report: ");
    String report = input.nextLine();

    System.out.println("Enter number of subjects: ");
    int subjects = input.nextInt();

      int[] marks = new int[subjects];

      for(int i=0; i<marks.length; i++){
      System.out.println("Enter mark for subject  " + (i+1) + ": ");
      marks[i] = input.nextInt();
      }

      int total =0;

      for(int i=0; i< marks.length; i++){
        total += marks[i];
      }
      double average = total/ (double) marks.length;

      System.out.println("Total: "+ total);
      System.out.println("Average: "+average);


      //Grade calculation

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



     // System.out.println("Do you want to enter another student? (yes/no):  ");
     // continueChoice = input.nextLine();

    //} while
    //(continueChoice.equalsIgnoreCase("yes"));

   // System.out.println("Program ended.");*/
  }
  
}

