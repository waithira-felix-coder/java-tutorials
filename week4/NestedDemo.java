package week4;

/*
 * A simple example to demonstrate nested classes in Java.
 * Nested classes are classes that are defined within another class. They can be used to logically group classes that are only used in one place, increase encapsulation, and improve readability. In this example, we have an outer class "Outer" that contains a static nested class "NestedDemo". The NestedDemo class has a static method "print" that prints a message to the console. In the main method of the Outer class, we call the print method of the NestedDemo class to demonstrate how to access and use a nested class in Java.
 */

public class NestedDemo {
   public static void main(String[] arguments) {
	   Outer.NestedDemo.print();
   }
}

class Outer {
   static class NestedDemo {
      public static void print() {
         System.out.println("This is my nested class");
      }
   }
}
