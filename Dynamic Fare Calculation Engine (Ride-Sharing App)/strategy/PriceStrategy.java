package strategy;
import model.FareEstimation;
import model.RideDetails;

public interface PriceStrategy {
    public FareEstimation pricecal(RideDetails rd);
}
