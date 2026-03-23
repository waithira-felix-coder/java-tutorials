package week5;
/* 
 * A simple example to demonstrate the Boolean class in Java.
 * The Boolean class is a wrapper class for the primitive type boolean. It provides methods for converting between boolean values and strings, as well as methods for comparing Boolean objects. In this example, we create two Boolean objects, b1 and b2, with values true and false respectively. We then use the compareTo method to compare the two Boolean objects and print the result based on whether they are equal, or if one is true while the other is false.
 */
public class BooleanDemo {
   public static void main(String[] args) {

      // create 2 Boolean objects b1, b2
      Boolean b1, b2;

      // assign values to b1, b2
      b1 = Boolean.valueOf(true);
      b2 = Boolean.valueOf(false);

      // create an int res
      int res;

      // compare b1 with b2
      res = b1.compareTo(b2);

      String str1 = "Both values are equal ";
      String str2 = "Object value is true";
      String str3 = "Argument value is true";
      if( res == 0 ) {
      	System.out.println( str1 );
      } else if( res > 0 ) {
         System.out.println( str2 );
      } else if( res < 0 ) {
         System.out.println( str3 );
      }
   }
}
