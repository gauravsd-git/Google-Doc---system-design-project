package document_element;

//Concrete implementation for image element.
public class ImageElement implements DocumentElement{

    private final String imagePath;

    public ImageElement(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String render() {
        return "[Image: " + imagePath +"]";
    }
}
