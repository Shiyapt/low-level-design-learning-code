import model.FareEstimation;
import model.RideDetails;
import strategy.PriceStrategy;

public class RideService {

    private PriceStrategy ps;
    private FareEstimation fE;

    public RideService(PriceStrategy ps){
            this.ps=ps;
    }

    public double calAmount(RideDetails rd){
           fE=ps.pricecal(rd);
           return fE.getFinalAmount();
    }

}
