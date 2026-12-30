//not the thread safe
// public class singleton {

//     private static singleton instance=null;
    
//     private singleton(){
//         System.out.println("object created!!");
//     }
//     public static singleton getInstance(){
//             if(instance==null){
//                 instance=new singleton();
//             }
//             return instance;
//     }
// }


//thread safe
// public class singleton {

//     private static singleton instance=null;
    
//     private singleton(){
//         System.out.println("object created!!");
//     }

//     public static singleton getInstance(){
//         if(instance==null){
//         synchronized (singleton.class) {
//             if(instance==null){
//                 instance=new singleton();
//             }
//         }
//         }
//         return instance;
//     }
// }

//next level modification but it is time taking (eger initilization)
public class singleton{
    private static singleton instance=new singleton();
    
    public singleton(){
            System.out.println("object created");
    }
    
    public static singleton getInstance(){
        return instance;
    }

}