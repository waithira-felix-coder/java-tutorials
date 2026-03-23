package week5;
/* 
 * A simple example to demonstrate array operations in Java.
 * In this example, we create an array of doubles called myList and perform several operations on it. We first print all the elements of the array using a for loop. Then, we calculate the total sum of the elements in the array by iterating through it again and adding each element to a total variable. Finally, we find the largest element in the array by comparing each element to a max variable that is initially set to the first element of the array. The results of these operations are printed to the console.
 * Arrays are a fundamental data structure in Java that allow you to store multiple values of the same type in a single variable. They provide a way to organize and manipulate collections of data efficiently. In this example, we demonstrate how to perform basic operations on an array, such as iterating through its elements, calculating the sum, and finding the maximum value.
 */

public class ArrayOperations {

   public static void main(String[] args) {
      double[] myList = {1.9, 2.9, 3.4, 3.5};

      // Print all the array elements
      for (int i = 0; i < myList.length; i++) {
         System.out.println(myList[i] + " ");
      }
     
      // Summing all elements
      double total = 0;
      for (int i = 0; i < myList.length; i++) {
         total += myList[i];
      }
      System.out.println("Total is " + total);
      
      // Finding the largest element
      double max = myList[0];
      for (int i = 1; i < myList.length; i++) {
         if (myList[i] > max) max = myList[i];
      }
      System.out.println("Max is " + max);  
   }
}
