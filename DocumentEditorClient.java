import model.Document;
import model.DocumentEditor;
import persistence_layer.FileStorage;
import persistence_layer.Persistences;

//Client
public class DocumentEditorClient {
    public static void main(String[] args) {
        Document document = new Document();
        Persistences persistences = new FileStorage();
        DocumentEditor editor = new DocumentEditor(document, persistences);

        //Example scenario
        editor.addText("Hello, world!");
        editor.addNewLine();
        editor.addText("It is a example document of this (google doc - mini project)");
        editor.addTabSpace();
        editor.addText("Inserted a text after a tab space");
        editor.addNewLine();
        editor.addImage("picture.jpg");

        //Display the final Document.
        System.out.println(editor.renderDocument());

        editor.saveDocument();
    }
    
}
