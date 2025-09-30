package Structural.Decorator;


public class BoldDecorator extends TextDecorator {
    // Constructor delegates to the abstract decorator
    public BoldDecorator(Text text) throws Exception {
        super(text);
    }

    // Adds new behavior (HTML tag) to the output
    @Override
    public String render() throws Exception {
        return "<b>" + super.render() + "</b>";
    }
}
// Create similar files for ItalicDecorator.java and UnderlineDecorator.java