package strategy;

import model.FareEstimation;
import model.RideDetails;

public class SurgeHourPrice implements PriceStrategy{

    private  String strategy="SurgeHourPrice";

     public FareEstimation pricecal(RideDetails rd){
        FareEstimation fareE;
        private double amt;
            amt=rd.getBaseFare()*1.5;
            fareE=new FareEstimation(strategy,amt,"charging 1.5X for the fastest ride!!");
            return fareE;
    }
}
