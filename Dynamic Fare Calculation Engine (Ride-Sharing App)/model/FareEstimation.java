package model;
public class FareEstimation {
    String strategyName;
    double finalAmount;
    String breakdown;

    public FareEstimation(String strategyName,double finalAmount,String breakdown){
            this.strategyName=strategyName;
            this.finalAmount=finalAmount;
            this.breakdown=breakdown;
    }


    public double getFinalAmount() {
        return finalAmount;
    }
}
