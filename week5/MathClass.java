package week5;

/* 
 * A simple example to demonstrate the Math class in Java.
 * The Math class in Java provides a collection of static methods for performing basic mathematical operations such as exponentiation, logarithms, trigonometric functions, and more. In this example, we demonstrate the use of the Math class by calculating the power of a number using the pow method and finding the square root of a number using the sqrt method. We also print the results to the console to illustrate how to use these methods effectively.
 * The Math class is part of the java.lang package, which is automatically imported into every Java program. It provides a convenient way to perform mathematical calculations without needing to implement these functions manually. The methods in the Math class are static, meaning they can be called directly on the class without needing to create an instance of it. This makes it easy to perform mathematical operations in a straightforward and efficient manner.
 */


public class MathClass {

   public static void main(String[] args) {

      // get two double numbers
      double x = 60984.1;
      double y = -497.99;

      // get the natural logarithm for x
      System.out.println("Math.log(" + x + ")=" + Math.log(x));

      // get the natural logarithm for y
      System.out.println("Math.log(" + y + ")=" + Math.log(y));

      // get the max value
      System.out.println("Math.max(" + x + ", y" + ")=" + Math.max(x,y));

      // get the min value
      System.out.println("Math.min(" + x + ", y" + ")=" + Math.min(x,y));

   }
}
