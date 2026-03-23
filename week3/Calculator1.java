//Static Binding
//Static binding, also known as early binding, is a process in which the method to be executed is determined at compile-time based on the reference type of the object. In static binding, the method call is resolved to a specific method implementation during compilation, and it does not consider the actual object type at runtime. This means that if a method is called on a reference variable, the method that will be executed is determined by the type of the reference variable, not the type of the object it points to. Static binding is typically used for static methods, private methods, and final methods in Java.
//In the provided code, the "add" method is overloaded with two different parameter lists. The method that will be executed is determined at compile-time based on the number of arguments passed to the method. If two arguments are passed, the first "add" method will be executed, and if three arguments are passed, the second "add" method will be executed. This demonstrates static binding, as the method to be executed is determined at compile-time based on the reference type of the object (in this case, the number of parameters) rather than the actual object type at runtime.

package week3;

public class Calculator1 {
  public int add(int a, int b) {
    return a + b;
  }

  public int add(int a, int b, int c) {
    return a + b + c;
  }
  //In the case of static binding:

  /* public static int add(int a, int b, int c) {
    return a + b + c;

   public static int add(int a, int b, int c) {
   return a + b+ c;*/
    
  }
//running the Tester1 class will demonstrate how static binding works, as it will call the "add" method with different numbers of arguments, showing different outputs based on the method signature that matches the number of arguments passed.