package ObserVable;

import Observer.StockObserver;

public  interface StockObservable {
        public void subscribe(StockObserver s);
        public void unsubscribe(StockObserver s);
        public void setPrice(double price);
}
