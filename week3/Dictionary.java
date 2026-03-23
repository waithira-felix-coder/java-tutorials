//This program demonstrates the use of a HashMap in Java to create a simple dictionary application. It allows users to input product names and their corresponding prices, which are stored in the HashMap. The user can then search for products by name to retrieve their prices. The program continues to accept product entries until the user types "done" and allows searching until the user types "exit". This illustrates how to use a HashMap for storing key-value pairs and retrieving values based on keys in Java.

import java.util.*;

public class Dictionary {
  public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        HashMap<String, Double> products = new HashMap<>();//Creating a HashMap to store product names and their prices

        String name;
        double price;

        while(true) {

            System.out.print("Enter product name (or 'done'): ");
            name = input.nextLine();

            if(name.equalsIgnoreCase("done"))//If the user types "done", the loop will terminate, allowing the user to stop entering products.
                break;

            System.out.print("Enter price: ");
            price = input.nextDouble();
            input.nextLine();

            products.put(name, price);
        }

        while(true) {

            System.out.print("Enter product to search (or 'exit'): ");
            name = input.nextLine();

            if(name.equalsIgnoreCase("exit"))//If the user types "exit", the loop will terminate, allowing the user to stop searching for products.
                break;
//The program checks if the entered product name exists in the HashMap. If it does, it retrieves and prints the price. If not, it informs the user that the product was not found.
            if(products.containsKey(name)) {
                System.out.println("Price: " + products.get(name));
            } else {
                System.out.println("Product not found!");
            }
        }

    }
}
