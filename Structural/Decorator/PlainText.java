package Structural.Decorator;
import Shared.Logger.Logger;


public class PlainText implements Text {
    private String content;
    private static Logger logger = Logger.getInstance();

    public PlainText(String content) throws Exception {
        // Validation (Gold Standard)
        if (content == null || content.isEmpty()) {
            logger.error("Plain text content cannot be empty.");
            throw new Exception("Text content is required.");
        }
        this.content = content;
        logger.info("PlainText component created.");
    }

    @Override
    public String render() {
        return content;
    }
}