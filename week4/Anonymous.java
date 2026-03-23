package week4;
/* 
 * A simple example to demonstrate anonymous classes in Java.
 * Anonymous classes are classes that are defined without a name and are instantiated at the same time. They are often used to create instances of abstract classes or interfaces with specific implementations. In this example, we have an abstract class "Engine" and a class "Vehicle" that takes an Engine instance as a parameter. The main method creates an anonymous class that implements the Engine interface and provides a specific implementation for the engineType method.
 * When the transport method of the Vehicle class is called, it uses the anonymous class to print the type of engine being used. This demonstrates how anonymous classes can be used to provide specific implementations for abstract classes or interfaces without needing to create a separate named class.
 * Advantages of anonymous classes include:
 * 1. Conciseness: They allow you to create and use a class in a
 * single expression, which can make the code more concise and easier to read when the class is only needed in one place.
 * 2. Encapsulation: They can help to encapsulate the implementation details of a class that is only used in a specific context, reducing the scope of the class and improving code organization.
 * 3. Flexibility: They can be used to create instances of abstract classes or interfaces without needing to create a separate named class, which can be useful for quick implementations or when the class is not needed elsewhere in the code.
 */

abstract class Engine {
   public abstract void engineType();
}
class Vehicle {
   public void transport(Engine e) {
      e.engineType();
   }
}
public class Anonymous {
   public static void main(String args[]) {
      Vehicle v = new Vehicle();
      v.transport(new Engine() {
         @Override
         public void engineType() {
            System.out.println("Turbo Engine");
         }
      });
   }
}
