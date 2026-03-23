//Dynamic Binding 
//Dynamic binding is a process in which a call to an overridden method is resolved at runtime rather than compile-time. It allows Java to determine which method to execute based on the actual object type at runtime, rather than the reference type at compile-time. This is a key feature of polymorphism in Java, enabling flexibility and dynamic behavior in object-oriented programming.
//In the provided code, the "move()" method in the "Dog" class calls "super.move()", which invokes the "move()" method of the "Animal" class. This demonstrates dynamic binding, as the method to be executed is determined at runtime based on the actual object type (Dog) rather than the reference type (Animal). When the "move()" method is called on an instance of the "Dog" class, it will execute the overridden method in the "Dog" class, which includes a call to the superclass method, showcasing how dynamic binding works in Java.

package week3;

public class Animal {
  public void move() {
    System.out.println("Animals can move");
  }

}

class Dog extends Animal {
  public void move() {

    super.move(); //invokes the super class method
    System.out.println("Dogs can walk and run");
  }
}
