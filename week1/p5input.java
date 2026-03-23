//package week1;

import java.util.Scanner;

public class p5input {
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter your name: ");
    String name = input.nextLine();

    System.out.print("Enter num1: ");
    int num1 = input.nextInt();

    System.out.println("Enter num2: ");
    int num2 = input.nextInt();

    System.out.print("Hello " + name);
    System.out.print("The sum is: "+ (num1+num2));
    System.out.println("The product is: " +(num1 * num2));

    if((num1 + num2) %2 ==0){
      System.out.println("The number is Even.");
    } else{
      System.out.println("It's an odd number.");
    }
  }

}
