package week2;
//This program demonstrates the concept of method overloading in Java. It defines a class "Calculator" with two overloaded methods named "add". The first method takes two integer parameters and returns their sum, while the second method takes three integer parameters and returns their sum. This allows the "add" method to be called with different numbers of arguments, showcasing how method overloading works in Java.
public class Calculator {
   public static int add(int a, int b) {
      return a + b;
   }

   public static int add(int a, int b, int c) {
      return a + b + c;
   }
}

 /* public static void main(String args[]){
      System.out.println(Calculator.add(20, 40));
      System.out.println(Calculator.add(40, 50, 60));
   }

*/
