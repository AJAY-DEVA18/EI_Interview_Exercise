package Behavioral.Strategy;
import Shared.Logger.Logger;


class SMSNotification implements NotificationStrategy {
     private static Logger logger = Logger.getInstance();
    public void notifyUser(String userName, String videoTitle) throws Exception {
        if (userName == null || userName.isEmpty()) {
            throw new Exception("Invalid user for SMS notification");
        }
        System.out.println("SMS sent to " + userName + ": New video -> " + videoTitle);
        Logger.getInstance().info("SMS notification sent to " + userName + " for video: " + videoTitle);
    }
}
