//package week1;
//Program to get the multiplication of any number based on the input
import java.util.Scanner;

public class p8loops {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter a number to get the multiplication table: ");
    int num = input.nextInt();

    for(int i =1; i<=10; i++){
      System.out.println(num + "x" + i +"= "+ (num*i));
    }

  }
}
