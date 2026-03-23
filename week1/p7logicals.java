//package week1;

//Simple program to autheticate users account details, checks the length of password and also it's correctness
import java.util.Scanner;

public class p7logicals {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Enter username: ");
    String username = input.nextLine();

    System.out.println("Enter Password: ");
    String password = input.nextLine();

     if(password.length()<6){
      System.out.println("Password too short!!");
    }

     else if(username.equals("Felix") && password.equals("java123")){
      System.out.println("Login Successful.");
    }
    else{
      System.out.println("Access denied!");
    }

  }
}
