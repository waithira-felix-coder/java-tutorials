package week5;

/* Final arrays in Java are arrays that are declared with the final keyword. This means that once a final array is initialized, its reference cannot be changed to point to a different array. However, the contents of the array can still be modified. In this example, we demonstrate how to create and use final arrays in Java using three different methods: direct initialization, indexing, and using a for loop. We create an integer array, a string array, and a double array, and print their contents to the console. This illustrates how final arrays work in Java and how they can be used effectively in your programs.
 * A simple example to demonstrate the use of final arrays in Java.
 * In this example, we create three final arrays: array1, array2, and array3. Each array is initialized with specific values, and we print their contents using for loops. The final keyword ensures that the array references cannot be changed after initialization.
 * The first array, array1, is an integer array initialized with the values 1, 2, and 3. The second array, array2, is a string array that is initialized using indexing to assign values to each element. The third array, array3, is a double array that is populated using a for loop to assign values based on a simple formula. Finally, we print the contents of each array to the console.
 */
public class FinalArrays {
   public static void main(String args[]) {

      // Using direct initialization
      final int[] array1 = {1, 2, 3};
      System.out.println("Using direct initialization");
      for (int i = 0; i < array1.length; i++) {
         System.out.print(array1[i] + " ");
      }

      // Using indexing
      final String[] array2 = new String[3];
      array2[0] = "Welcome";
      array2[1] = "to";
      array2[2] = "TutorialsPoint";
      System.out.println("\n\nUsing indexing ");
      for (int i = 0; i < array2.length; i++) {
         System.out.print(array2[i] + " ");
      }

      // Using for loop 
      final double[] array3 = new double[3];
      for (int i = 0; i < array3.length; i++) {
         array3[i] = (i + 1) * 1.5;
      }
      System.out.println("\n\nUsing for loop");
      for (int i = 0; i < array3.length; i++) {
         System.out.print(array3[i] + " ");
      }
   }
}
