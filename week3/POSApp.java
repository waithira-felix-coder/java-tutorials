//package week3;
//This program simulates a simple Point of Sale (POS) application. It defines a "Product" class with attributes for name, amount, and price, along with methods to calculate the total price based on quantity and to handle purchases by reducing stock. The main method creates an instance of the "Product" class, prompts the user to enter the quantity they wish to purchase, calculates the total cost with applicable discounts, and processes the purchase while updating the stock accordingly.

import java.util.Scanner;

class Product {

    String name;
    int amount;
    double price;

    // Constructor
    Product(String name, int amount, double price) {
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    // Method to calculate price
    public double getPrice(int quantity) {

        double total = quantity * price;

        if (quantity >= 100) {
            total = total * 0.80;   // 20% discount
        }
        else if (quantity >= 10) {
            total = total * 0.90;   // 10% discount
        }

        return total;
    }

    // Method to reduce stock
    public void doPurchase(int quantity) {

        if(quantity <= amount) {
            amount -= quantity;
            System.out.println("Purchase successful.");
            System.out.println("Remaining stock: " + amount);
        }
        else {
            System.out.println("Not enough stock.");
        }
    }
}

public class POSApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Product p = new Product("Laptop", 150, 50000);

        System.out.print("Enter quantity to buy: ");
        int qty = input.nextInt();

        double cost = p.getPrice(qty);

        System.out.println("Total cost: Ksh " + cost);

        p.doPurchase(qty);
    }
}
