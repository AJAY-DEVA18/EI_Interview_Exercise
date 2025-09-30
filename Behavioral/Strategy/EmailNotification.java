package Behavioral.Strategy;
import Shared.Logger.Logger;



public class EmailNotification implements NotificationStrategy {
    private static Logger logger = Logger.getInstance();

    @Override
    public void notifyUser(String userName, String videoTitle) throws Exception {
        if (userName == null || userName.isEmpty()) {
            logger.error("Invalid user for Email notification.");
            throw new Exception("Invalid user for Email notification"); // Validation/Exception Handling
        }
        System.out.println("[Email] sent to " + userName + ": " + videoTitle);
        logger.info("Email notification successful for " + userName);
    }
}
// Create similar files for SMSNotification.java and PushNotification.java