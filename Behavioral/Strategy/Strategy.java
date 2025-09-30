
package Behavioral.Strategy;
import Shared.Logger.Logger;



public class Strategy {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();

        UserStrategy ajay = new UserStrategy("Ajay", new EmailNotification());
        UserStrategy arun = new UserStrategy("Arun", new SMSNotification());

        ajay.notifyUser("Strategy Pattern Basics");
        arun.notifyUser("Strategy Pattern with Java");


        ajay.setNotificationStrategy(new PushNotification());
        ajay.notifyUser("Runtime Strategy Change");


        UserStrategy invalidUser = new UserStrategy("", new EmailNotification());
        invalidUser.notifyUser("This should trigger an error");

        logger.info("Strategy Pattern Demo completed.");
    }
}