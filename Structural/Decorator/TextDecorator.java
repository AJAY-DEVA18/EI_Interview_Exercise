
package Structural.Decorator;
import Shared.Logger.Logger;


public abstract class TextDecorator implements Text {
    protected Text text;
    private static Logger logger = Logger.getInstance();

    public TextDecorator(Text text) throws Exception {
        // Defensive Programming: Ensures we only wrap valid components
        if (text == null) {
            logger.error("Cannot decorate a null Text component.");
            throw new Exception("Decoration requires a valid Text component.");
        }
        this.text = text;
    }

    // Delegation: Delegates the rendering to the wrapped object
    @Override
    public String render() throws Exception {
        return text.render();
    }
}