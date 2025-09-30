package Creational.Singleton;


import Shared.Logger.Logger;
import java.util.Scanner;


public class Singleton {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance(); 
        LoginSystem loginSystem = new LoginSystem();
        
        System.out.println("===== SINGLETON (Logger) DEMO =====");
        
        
        
        
        Scanner sc = new Scanner(System.in);
        String username, password;

        try {
            System.out.print("Enter username (Try Ajay): ");
            username = sc.nextLine();
            System.out.print("Enter password (Try 1234): ");
            password = sc.nextLine();
            
            loginSystem.login(username, password);
            
            
            logger.info("Main application loop finished processing login.");
            
        } catch (Exception e) {
            logger.error("A transient error occurred in the main loop: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}