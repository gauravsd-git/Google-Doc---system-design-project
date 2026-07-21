package model;

import document_element.ImageElement;
import document_element.NewLineElement;
import document_element.TabSpaceElement;
import document_element.TextElement;
import persistence_layer.Persistences;

//Managing client interactions.
public class DocumentEditor {

    private final Document document;
    private final Persistences storage;
    private String renderedDocument = "";

    public DocumentEditor(Document document, Persistences storage){
        this.document = document;
        this.storage = storage;
    }

    public void addText(String text){
        document.addElement(new TextElement(text));
    }
    public void addImage(String imagePath){
        document.addElement(new ImageElement(imagePath));
    }

    //Adds a new line to the document.
    public void addNewLine(){
        document.addElement(new NewLineElement());
    }

    //Adds a tab space to the Document.
    public void addTabSpace(){
        document.addElement(new TabSpaceElement());
    }

    public String renderDocument(){
        if(renderedDocument.isEmpty()){
            renderedDocument = document.render();
        }
        return renderedDocument;
    }

    public void saveDocument(){
        storage.save(renderDocument());
    }
}
