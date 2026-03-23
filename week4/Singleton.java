package week4;

/*
 * A simple example to demonstrate the Singleton design pattern in Java.
 * The Singleton pattern is a software design pattern that restricts the instantiation of a class to a single instance and provides a global point of access to that instance. In this example, we have a class "ClassicSingleton" that implements the Singleton pattern by having a private static variable to hold the single instance of the class, a private constructor to prevent instantiation from outside the class, and a public static method "getInstance" that returns the single instance of the class. The "Singleton" class demonstrates how to use the Singleton by calling the getInstance method and invoking a method on the singleton instance.
 * Advantages of the Singleton pattern include:
 * 1. Controlled Access: It ensures that there is only one instance of a class and provides a global point of access to that instance, which can be useful for managing shared resources or coordinating actions across the system.
 * 2. Lazy Initialization: The Singleton instance is created only when it is needed, which  can help to improve performance and reduce memory usage in cases where the instance is not always required.
 * 3. Flexibility: The Singleton pattern can be implemented in various ways (e.g., using eager initialization, lazy initialization, or double-checked locking) to suit different use cases and requirements.
 */
class ClassicSingleton {

   private static ClassicSingleton instance = null;
   private ClassicSingleton() {
      // Exists only to defeat instantiation.
   }

   public static ClassicSingleton getInstance() {
      if(instance == null) {
         instance = new ClassicSingleton();
      }
      return instance;
   }
   
   protected void demoMethod( ) {
      System.out.println("demoMethod for singleton");
   }
}
public class Singleton {

   public static void main(String[] args) {
      ClassicSingleton tmp = ClassicSingleton.getInstance( );
      tmp.demoMethod( );
   }
}
