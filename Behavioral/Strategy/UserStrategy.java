
package Behavioral.Strategy;
import Shared.Logger.Logger;



public class UserStrategy {
    private String name;
    private NotificationStrategy strategy;
    private static Logger logger = Logger.getInstance();

    public UserStrategy(String name, NotificationStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
        logger.info("UserStrategy created: " + (name.isEmpty() ? "Unknown" : name));
    }

    public void notifyUser(String videoTitle) {
        try {
            strategy.notifyUser(name, videoTitle);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            logger.error("Notification failed for user: " + name + " | Reason: " + e.getMessage());
        }
    }

    public void setNotificationStrategy(NotificationStrategy strategy) {
        this.strategy = strategy;
        logger.info("Notification strategy changed for user: " + name);
    }
}