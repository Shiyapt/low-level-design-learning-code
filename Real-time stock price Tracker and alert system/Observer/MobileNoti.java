package Observer;

public class MobileNoti implements StockObserver {
        private String name;
        
        public MobileNoti(String name){
            this.name=name;
        }
        public void update(String stockname,double price){
                System.out.println("hi, "+name+" "+ stockname +"price has changed as "+price);
        }
        
}
