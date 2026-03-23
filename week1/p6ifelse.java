//package week1;

//Simple program to grade students and generate recommendations based on their score input
import java.util.Scanner;

public class p6ifelse {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter your name: ");
    String name =input.nextLine();

    System.out.print("Enter your marks(1- 100): ");
    int mark =input.nextInt();

    if(mark < 0 || mark >100){
      System.out.println("Invalid marks entered!!");
    }
    else if(mark>=80 && mark >90){
      System.out.println("Excellent Performance!" + name);
    }

    else if(mark >=80){
      System.out.println(name+" is the highest mark");
      System.out.println("Scored A");
    } else if(mark >= 60){
      System.out.println(name+ " did great!");
      System.out.println("Scored B");
    } else if(mark >= 40){
      System.out.println(name+ " pullup your socks");
      System.out.println("Scored C");
    } 
     else{
       System.out.println(name+" is the lowest mark");
      System.out.println("Fail!!");
    }


  }
}
