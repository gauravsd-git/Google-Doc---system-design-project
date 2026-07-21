package persistence_layer;

import java.io.FileWriter;
import java.io.IOException;

//FileStorage implementation for persistence.
public class FileStorage implements Persistences {
    @Override
    public void save(String data) {
        try{
            FileWriter outFile = new FileWriter("document.text");
            outFile.write(data);
            outFile.close();
        } catch (IOException e) {
            System.out.println("Error : Unable to open file for writting.");
        }
    }
}
