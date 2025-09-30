
package Behavioral.Observer;
import Shared.Logger.Logger;



public class UserObserver implements Subscriber {
    private String name;
    private static Logger logger = Logger.getInstance();

    public UserObserver(String name) {
        this.name = name;
        logger.info("UserObserver created: " + name);
    }

    @Override
    public void notify(String videoTitle) {
        System.out.println("   [Observer] " + name + " got notification: New video -> " + videoTitle);
        logger.info(name + " received notification for video: " + videoTitle);
    }
}