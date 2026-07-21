package document_element;

//Concrete implementation for new line elements.
public class NewLineElement implements DocumentElement{

    @Override
    public String render() {
        return "\n";
    }
}
