
package Structural.Adapter;
import Shared.Logger.Logger;


public class Adapter {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();

        try {
            System.out.println("--- Scenario 1: Successful Connection ---");
            SDCard mySD = new SDCard();
            
            USB adapter = new CardReaderAdapter(mySD);
            adapter.connectWithLaptop();

            System.out.println("\n--- Scenario 2: Adapter Fails Gracefully (Exception Handling) ---");
            
            new CardReaderAdapter(null);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            logger.error("Adapter Demo encountered an error: " + e.getMessage());
        }
    }
}