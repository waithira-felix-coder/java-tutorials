package week5;

/* 
 * A simple example to demonstrate the Character class in Java.
 * The Character class is a wrapper class for the primitive type char. It provides methods for manipulating and inspecting characters, such as checking if a character is a letter, digit, or whitespace, and converting characters to uppercase or lowercase. In this example, we create an integer code point (cp) and use the charCount method of the Character class to determine if it is a valid supplementary character. The charCount method returns 1 if the code point is a valid BMP (Basic Multilingual Plane) character and 2 if it is a valid supplementary character. We then print the appropriate message based on the result.
 */
public class CharacterDemo {
   public static void main(String[] args) {

      // create and assign values to int codepoint cp
      int cp = 0x12345;

      // create an int res
      int res;

      // assign the result of charCount on cp to res
      res = Character.charCount(cp);
      String str1 = "It is not a valid supplementary character";
      String str2 = "It is a valid supplementary character";

      // print res value
      if ( res == 1 ) {
         System.out.println( str1 );
      } else if ( res == 2 ) {
         System.out.println( str2 );
      }
   }
}
