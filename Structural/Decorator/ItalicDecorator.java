package Structural.Decorator;
class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(Text text) throws Exception {
        super(text);
    }

    @Override
    public String render() throws Exception {
        return "<i>" + super.render() + "</i>";
    }
}