package week2;
//This program demonstrates the concept of method overriding in Java. It defines a base class "Animal" with a method "move()" that prints a general message about animals moving. The "Dog" class extends the "Animal" class and overrides the "move()" method to provide a specific implementation for dogs, indicating that they can walk and run. When the "move()" method is called on an instance of the "Dog" class, it will execute the overridden method in the "Dog" class instead of the one in the "Animal" class, showcasing polymorphism in Java.
public class Animal {
   public void move() {
      System.out.println("Animals can move");
   }
}
class Dog extends Animal {
   public void move() {
      System.out.println("Dogs can walk and run");
   }
}

public class TestDog {

  public static void main(String args[]) {
    Animal a = new Animal(); // Animal reference and object
    Animal b = new Dog(); // Animal reference but Dog object

    a.move(); // runs the method in Animal class
    b.move(); // runs the method in Dog class
  }
}
