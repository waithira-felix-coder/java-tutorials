// A simple chatbot named Neyckie that responds to user input in a conversational manner.

import java.util.*;

public class ChatBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String userInput;

        System.out.println("Neyckie: Hello! I'm Neyckie.");

        while (true) {
            System.out.print("You: ");
            userInput = scanner.nextLine().toLowerCase().trim();

            if (userInput.equals("bye")|| userInput.contains("goodbye") || userInput.contains("see you")) {
                System.out.println("Neyckie: Goodbye! Have a great day.");
                break;
            } 
            else if (userInput.contains("hello") || userInput.contains("hi")|| userInput.contains("hey")) {
                System.out.println("Neyckie: Hello there! 😊");
            } 
            else if (userInput.contains("how are you")) {
                System.out.println("Neyckie: I'm just code, but I'm running perfectly!");
            } 
            else if (userInput.contains("name")) {
                System.out.println("Neyckie: I'm Neyckie, what can I do for you?");
            } 
            else if (userInput.contains("help")) {
                System.out.println("Neyckie: You can greet me, ask my name, or say bye.");
            }
            else if (userInput.contains("what's up") || userInput.contains("how's your day")) {
                System.out.println("Neyckie: I'm doing fine, anything you want to talk about?");
            }
            else if (userInput.contains("can I trust you?")) {
                System.out.println("Neyckie: Sure, go on share it with me, don't carry the burden alone.");
            }
            else if (userInput.contains("project")) {
                System.out.println(
                        "Neyckie: Keep on improving, that's a great move. I believe in your capabilities to change the world. You got this!");
            }
            else if (userInput.contains("story") || userInput.contains("talk to") || userInput.contains("chat")) {
                System.out.println(
                        "Neyckie: That's crazy 😂. But I've a story to share with you today. would you love to hear it.");
            }
            else if (userInput.contains("yeah") || userInput.contains("yes please")) {
                System.out.println("Neyckie: Okay, you got me this time.");
                System.out.println("Long ago...");
            }
            else {
                System.out.println("Neyckie: I don't understand that yet.");
            }
        }

        scanner.close();
    }
}
