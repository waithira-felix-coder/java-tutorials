package week4;
//This program demonstrates the use of instance initializer blocks in Java. An instance initializer block is a block of code that is executed when an instance of a class is created, before the constructor is called. In this program, we have an instance initializer block that prints a message to the console, and a constructor that also prints a message. When we create an instance of the "InstanceInit" class in the main method, both the instance initializer block and the constructor will be executed, showing the order of execution in Java.
class Instance2 {
   Instance2(){
      System.out.println("Inside super constructor");
   }
}

/*public class Tester extends Instance2 {
   int a;
   {
      System.out.println("Inside instance initializer block");
      a = 10;
   }

   Tester(){
      System.out.println("Inside constructor");
   }

   public static void main(String[] arguments) {
      Tester test = new Tester();
      System.out.println("Value of a: " + test.a);
   }
}
*/
//running tester class to see the output of instance initializer block and constructor.