//This program calculates the hire cost and deposit for renting a bicycle based on the season and number of days. The user is prompted to enter the season and the number of days they want to rent the bicycle. The program uses a switch statement to determine the rate per day based on the season, and then calculates the total cost and the deposit required. The deposit is calculated as 40% of the total cost. Finally, the program outputs the hire cost and the deposit required.

import java.util.Scanner;

public class BicycleProject {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    String season;
    int days;
    int rate = 0;
    
    System.out.print("Enter the season (Spring, Summer, Autumn, Winter): ");
    season = input.nextLine();

    System.out.print("Enter the number of days: ");
    days = input.nextInt();
    switch (season.toLowerCase()) {
      case "spring":
        rate = 150;
        break;
      case "summer":
        rate = 225;
        break;
      case "autumn":
        rate = 125;
        break;
      case "winter":
        rate = 95;
        break;
      default:
        System.out.println("Invalid season entered.");
        return; // Exit the program if an invalid season is entered
    }
    int totalCost = rate * days;
    double deposit = totalCost * 0.40; // Calculate the deposit as 40% of the total cost
    
    System.out.println("Hire cost: Ksh " + totalCost);
    System.out.println("Deposit required: Ksh " + deposit);
  }
}
