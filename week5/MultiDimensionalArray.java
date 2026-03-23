package week5;
/* 
 * A simple example to demonstrate multi-dimensional arrays in Java.
 * In this example, we create a 2D array of integers called myArray_1 and a 2D array of strings called myArray_2. We then print the elements of myArray_1 using nested for loops, which allow us to access each element in the 2D array by iterating through its rows and columns. For myArray_2, we use the Arrays.deepToString() method, which provides a convenient way to convert a multi-dimensional array into a string representation for easy printing. This example illustrates how to work with multi-dimensional arrays in Java and how to display their contents effectively.
 */
import java.util.Arrays;
public class MultiDimensionalArray {
   public static void main(String[] args) {
      
      //Using nested for loops
      int[][] myArray_1= {
         {1, 2, 3},
         {4, 5, 6},
         {7, 8, 9}
      };
      System.out.println("Printing a 2D array using nested loops:");
      for (int i = 0; i < myArray_1.length; i++) {
         for (int j = 0; j < myArray_1[i].length; j++) {
            System.out.print(myArray_1[i][j] + " ");
         }
         System.out.println();
      }

      // Using Arrays.deepToString() method
      String[][] myArray_2 = {
         {"Welcome", "to", "Tutorials"},
         {"Point", "start", "learning"}
      };
      System.out.println("\nPrinting a 2D array using Arrays.deepToString:");
      System.out.println(Arrays.deepToString(myArray_2));
   }
}
