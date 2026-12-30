import java.util.ArrayList;


//it is responsible for only manage array
public class Document{

   ArrayList<DocumentElement> elements=new ArrayList<>();

   //addtext
   public void adddata(DocumentElement s){
        elements.add(s);
   }

   //addimg
    public void addimg(DocumentElement s){
        elements.add(s);
   }

   public String rander(){
        StringBuilder result = new StringBuilder();
        for(DocumentElement element : elements) {
            result.append(element.rander());
        }
        return result.toString();
    }

}