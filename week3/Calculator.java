//method overloading
//Method overloading is a feature in Java that allows a class to have more than one method with the same name, as long as their parameter lists are different. This means that you can define multiple methods with the same name but different types or numbers of parameters. The correct method to call is determined at compile-time based on the arguments passed to the method. Method overloading is a way to achieve polymorphism in Java, allowing you to perform similar operations with different types of data or different numbers of parameters without having to use different method names.
//This program demonstrates the concept of method overloading in Java. It defines a class "Calculator" with two overloaded methods named "add". The first method takes two integer parameters and returns their sum, while the second method takes three integer parameters and returns their sum. This allows the "add" method to be called with different numbers of arguments, showcasing how method overloading works in Java.
package week3;

public class Calculator {
  public static int
  add(int a, int b) {
    return a+b;
  }

  public static int
  add(int a , int c, int b){
    return a+ b+ c;
  }
}
