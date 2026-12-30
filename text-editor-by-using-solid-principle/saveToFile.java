import java.io.BufferedWriter;
import java.io.FileWriter;

public class saveToFile implements persistence{

    public void save(String data){
            //logic to save
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("document.html"));
            bw.write(data);
            bw.close();
            System.out.println("Document saved successfully!");
        } 
        catch (Exception e) {
        System.out.println("Error while saving document: " + e.getMessage());
        }
    }
}   
