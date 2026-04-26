package week6;

import java.io.*;
 
public class ReadFile {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("resume");
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();
        } catch (IOException e) {
            System.out.println("File not found.");
        }
    }
}
  

