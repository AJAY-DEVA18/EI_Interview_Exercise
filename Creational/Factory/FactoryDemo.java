
package Creational.Factory;
import Shared.Logger.Logger;


import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter shape (circle - square - rectangle - [error]): ");
        String input = sc.nextLine();

        try {
            Shape shape = ShapeFactory.getShape(input);
            shape.draw();
            logger.info("Shape drawn successfully: " + input);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            logger.error("Exception occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}