import ObserVable.Stock;
import Observer.EmailObserver;
import Observer.MobileNoti;
import Observer.StockObserver;

public class client {
    public static void main(String[] args) {
            Stock TCS=new Stock("TCS",20);
            StockObserver objObserver1=new EmailObserver("shivam",20);
            StockObserver objObserver2=new MobileNoti("shivam");
            TCS.subscribe(objObserver1);
            TCS.subscribe(objObserver2);
            TCS.setPrice(10);
            TCS.setPrice(5);
            TCS.setPrice(20);
             TCS.setPrice(20);
            TCS.setPrice(10);
            TCS.setPrice(30);
            TCS.setPrice(20);

    }
}
