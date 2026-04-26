package week6;

import java.util.Scanner; //importing Scanner class to take input from user

public class AgeChecker { //class to check age and voting eligibility
  public static void main(String[] args) { //main method to execute the program
    Scanner sc = new Scanner(System.in); //object of Scanner class to take input from user

    System.out.println("Enter your age to check: ");
    int age = sc.nextInt(); //taking age as input from user
    if(age<18) {
      System.out.println("You are a minor.");
      System.out.println("You are not eligible to vote.");
    } else if(age>=18 && age<65) {
      System.out.println("Issue ID card.");
      System.out.println("You are eligible to vote.");
    } else {
      System.out.println("You are a senior citizen.");
      System.out.println("You are eligible to vote.");
    }
  }
}
