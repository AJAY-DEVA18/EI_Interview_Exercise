package Structural.Decorator;


public class BoldDecorator extends TextDecorator {
    
    public BoldDecorator(Text text) throws Exception {
        super(text);
    }

    
    @Override
    public String render() throws Exception {
        return "<b>" + super.render() + "</b>";
    }
}
