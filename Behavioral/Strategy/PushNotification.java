package Behavioral.Strategy;
import Shared.Logger.Logger;


class PushNotification implements NotificationStrategy {
    private static Logger logger = Logger.getInstance();
    public void notifyUser(String userName, String videoTitle) throws Exception {
        if (userName == null || userName.isEmpty()) {
            throw new Exception("Invalid user for Push notification");
        }
        System.out.println("Push notification sent to " + userName + ": New video -> " + videoTitle);
        Logger.getInstance().info("Push notification sent to " + userName + " for video: " + videoTitle);
    }
}