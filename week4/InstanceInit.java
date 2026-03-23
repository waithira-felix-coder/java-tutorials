package week4;
//This program demonstrates the use of instance initializer blocks in Java. An instance initializer block is a block of code that is executed when an instance of a class is created, before the constructor is called. In this program, we have an instance initializer block that prints a message to the console, and a constructor that also prints a message. When we create an instance of the "InstanceInit" class in the main method, both the instance initializer block and the constructor will be executed, showing the order of execution in Java.
public class InstanceInit {
  static int a;
  {
    System.out.println("Inside instance initializer block");
    a = 10;
  }

  InstanceInit() {
    System.out.println("Inside constructor");
    a= 20;
  }

  public static void main(String[] args) {
    InstanceInit test = new InstanceInit();
    System.out.println("Value of a: " + test.a);
  }
}