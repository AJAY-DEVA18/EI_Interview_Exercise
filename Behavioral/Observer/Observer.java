package Behavioral.Observer;
import Shared.Logger.Logger;


public class Observer {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        try {
            YouTubeChannel channel = new YouTubeChannel("InfinixisTech");
            Subscriber ajay = new UserObserver("Ajay");
            Subscriber arun = new UserObserver("Arun");

            channel.addSubscriber(ajay);
            channel.addSubscriber(arun);

            channel.uploadVideo("Observer Pattern Explained!");
            channel.uploadVideo("Java Design Patterns Tutorial");

        } catch (Exception e) {
            logger.error("An error occurred in Observer Demo: " + e.getMessage());
        }
    }
}