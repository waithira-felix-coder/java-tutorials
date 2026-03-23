//continue statement is used to skip the current iteration of a loop and continue with the next iteration. It is often used in loops to skip certain conditions or to avoid executing specific code for certain iterations.

public class Continuestmt {
  public static void main(String[] args) {
    for (int i = 1; i <= 10; i++) {
      if (i % 2 == 0) {
        continue; // Skip the rest of the loop for even numbers
      }
      System.out.println(i); // This will only print odd numbers
    }
  }
}
