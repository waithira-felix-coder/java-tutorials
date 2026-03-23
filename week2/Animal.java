package week2;
//Method overriding is a feature in Java that allows a subclass to provide a specific implementation of a method that is already defined in its superclass. When a method in a subclass has the same name, return type, and parameters as a method in its superclass, the method in the subclass is said to override the method in the superclass. This allows for dynamic method dispatch, where the appropriate method is called based on the actual object type at runtime, rather than the reference type at compile-time. Method overriding is a key aspect of polymorphism in Java, enabling flexibility and dynamic behavior in object-oriented programming.
//This program demonstrates the concept of method overriding in Java. It defines a base class "Animal" with a method "move()" that prints a general message about animals moving. The "Dog" class extends the "Animal" class and overrides the "move()" method to provide a specific implementation for dogs, indicating that they can walk and run. When the "move()" method is called on an instance of the "Dog" class, it will execute the overridden method in the "Dog" class instead of the one in the "Animal" class, showcasing polymorphism in Java.
//This program demonstrates the concept of method overriding in Java. It defines a base class "Animal" with a method "move()" that prints a general message about animals moving. The "Dog" class extends the "Animal" class and overrides the "move()" method to provide a specific implementation for dogs, indicating that they can walk and run. When the "move()" method is called on an instance of the "Dog" class, it will execute the overridden method in the "Dog" class instead of the one in the "Animal" class, showcasing polymorphism in Java.
//Running the TestDog class will demonstrate how method overriding works, as it will call the "move()" method on both an instance of the "Animal" class and an instance of the "Dog" class, showing different outputs based on the class of the object.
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