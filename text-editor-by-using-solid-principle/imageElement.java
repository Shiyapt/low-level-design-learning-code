public class imageElement implements DocumentElement {
    
    Document doc=new Document();

    String comp;
    public imageElement (String img){
            comp=img;
    }
    
    public String rander(){
        return "[ "+comp+" ]";
    }
}
