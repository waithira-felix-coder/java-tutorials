//break statement is used to exit from a loop or switch statement before it has completed its normal execution. When the break statement is encountered, the control is transferred to the statement immediately following the loop or switch block.

public class Breakstmt {
  public static void main(String[] args) {
    for (int i = 1; i <= 10; i++) {
      if (i == 5) {
        break; // Exit the loop when i is equal to 5
      }
      System.out.println(i); // This will print numbers from 1 to 4
    }
  }
}
