package ObserVable;

import java.util.ArrayList;

import Observer.StockObserver;

public class Stock implements StockObservable {
        ArrayList<StockObserver> meth=new ArrayList<>();
        private double stockPrice;
        private String StockName;
        
        public Stock(String StockName,double stockPrice){
                this.StockName=StockName;
                this.stockPrice=stockPrice;
        }
        public void subscribe(StockObserver s){
            meth.add(s);
        }

        public void unsubscribe(StockObserver s){
            meth.remove(s);
        }

        public void setPrice(double price){
                if(stockPrice!=price){
                    stockPrice=price;
                    for(var val:meth){
                            val.update(StockName,stockPrice);
                    }
                }
        }
}
