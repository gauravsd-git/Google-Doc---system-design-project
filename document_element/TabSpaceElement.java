package document_element;

//Concrete implementation for image element.
public class TabSpaceElement implements DocumentElement{
    @Override
    public String render() {
        return "\t";
    }
}
