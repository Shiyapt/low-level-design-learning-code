package Observer;

public class EmailObserver implements StockObserver {
    private String name;
    private double targetPrice;
        public EmailObserver(String name,double targetPrice){
            this.name=name;
            this.targetPrice=targetPrice;
        }

        public void update(String stockname,double price){
                if(targetPrice<=price){
                    System.out.println("hii "+name+" this is Alart for you the current price of stock "+stockname +" :"+price);
                }
        }
   
}
