
package Behavioral.Observer;
import java.util.ArrayList;
import java.util.List;
import Shared.Logger.Logger;



public class YouTubeChannel {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String channelName;
    private static Logger logger = Logger.getInstance();

    public YouTubeChannel(String channelName) {
        this.channelName = channelName;
    }

    public void addSubscriber(Subscriber sub) {
        if (sub == null) { logger.warn("Attempted to add null subscriber."); return; }
        subscribers.add(sub);
        logger.info(sub.getClass().getSimpleName() + " subscribed to " + channelName);
    }

    public void uploadVideo(String title) {
        System.out.println("\nVideo uploaded on " + channelName + ": " + title);
        logger.info("Video uploaded on " + channelName + ": " + title);
        notifySubscribers(title);
    }

    private void notifySubscribers(String videoTitle) {
        for (Subscriber sub : subscribers) {
            sub.notify(videoTitle);
            logger.info("Notification sent to subscriber for video: " + videoTitle);
        }
    }
}