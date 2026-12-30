public class DocumentEditor {

    Document Docs;
    persistence storage;
    String randeredDoc;

    public DocumentEditor( Document Docs ,persistence storage){
                this.Docs=Docs;
                this.storage=storage;
    }


    //addimg
    public void addimg(String text){
        Docs.addimg(new textElement(text));
    }

    //addtext
    public void addText(String text){
        Docs.adddata(new imageElement(text));
    }

    //render
    public String render(){
        if (randeredDoc.isEmpty()) {
            randeredDoc = Docs.rander();
        }
        return randeredDoc;

    }
    //savetofile
    public void savetofile(){
           storage.save(randeredDoc);
    }

    //extention
    public void savetoDb(){
        //logic to save in mongodb sql extra
    }
    

}
