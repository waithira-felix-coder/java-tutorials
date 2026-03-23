package week4;

/* 
 * A simple example to demonstrate enums in Java.
 * Enums are a special type of class that represents a fixed set of constants. In this example, we have an enum "WEEKDAY" that represents the days of the week. Each day is an instance of the enum and has a description associated with it. The enum provides a way to define a closed set of values and ensures type safety.
 
Enums can be implemented in two ways:
1. By defining a constructor and fields to hold additional information about each constant, as shown in the Enum.java example.
2. By overriding the toString() method for each constant to provide a custom string representation, as shown in this Enum2.java example.

Important methods of enums include:
1. name(): Returns the name of the enum constant, exactly as declared in its enum declaration (returns a String).
2. ordinal(): Returns the position of the enum constant in its enum declaration, where the initial constant is assigned an ordinal of zero (returns an int).
3. values(): Returns an array containing all of the values of the enum in the order they are declared (returns an array of the enum type).

*/
enum WEEKDAY {
   
   // override the toString() method for custom description
   MONDAY{
      @Override
      public String toString() {
         return "Day 1";
      }
   },
   TUESDAY{
      @Override
      public String toString() {
         return "Day 2";
      }		
   },
   WEDNESDAY{
      @Override
      public String toString() {
         return "Day 3";
      }
   },
   THRUSDAY{
      @Override
      public String toString() {
         return "Day 4";
      }
   },
   FRIDAY{
      @Override
      public String toString() {
         return "Day 5";
      }
   },
   SATURDAY{
      @Override
      public String toString() {
         return "Day 6";
      }
   },
   SUNDAY{
      @Override
      public String toString() {
         return "Day 7";
      }
   };	
}
public class Enum2 {
   public static void main(String[] args) {
      // invoke toString() internally
      System.out.println(WEEKDAY.MONDAY);
      // invoke toString explicitly	  
      System.out.println(WEEKDAY.TUESDAY.toString());
      // invoke name() method to get the default name
      System.out.println(WEEKDAY.WEDNESDAY.name());
   }
}
