//package week1;

import java.util.Scanner;

public class p4arithmetic {
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Enter your name: ");
    String name = input.nextLine();

    System.out.println("Enter num1: ");
    int num1 = input.nextInt();

    System.out.println("Enter num2: ");
    int num2 = input.nextInt();
    //int num1 =1;
   // int num2 = 7;


    System.out.println("Hello" + name + ", these are the results of your program: ");
    System.out.println("Addition: "+ (num1+num2));
    System.out.println("Subtraction: "+(num2-num1));
    System.out.println("Multiplication: "+(num1 * num2));
    System.out.println("Division: "+ (num1 / num2));
    System.out.println("Remainder: "+(num1 % num2));

    if(num1 % 2 ==0){
      System.out.println("Even");
    } else{
      System.out.println("Odd");
      
    }
  }
}
