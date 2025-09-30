package Structural.Decorator;

import Shared.Logger.Logger;


import java.util.Scanner;

public class Decorator {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter text to format: ");
            String input = sc.nextLine();

        
            Text myText = new PlainText(input);
            System.out.println("1. Plain Text: " + myText.render());

            
            myText = new BoldDecorator(myText);
            System.out.println("2. Bold Text:  " + myText.render());

            
            myText = new ItalicDecorator(myText); 
            System.out.println("3. Italic+Bold: " + myText.render());

            

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            logger.error("Decorator Demo failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}