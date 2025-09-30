
package Structural.Decorator;
import Shared.Logger.Logger;


public abstract class TextDecorator implements Text {
    protected Text text;
    private static Logger logger = Logger.getInstance();

    public TextDecorator(Text text) throws Exception {
        
        if (text == null) {
            logger.error("Cannot decorate a null Text component.");
            throw new Exception("Decoration requires a valid Text component.");
        }
        this.text = text;
    }

    
    @Override
    public String render() throws Exception {
        return text.render();
    }
}