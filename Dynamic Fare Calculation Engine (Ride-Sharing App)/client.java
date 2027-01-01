import model.RideDetails;
import strategy.SurgeHourPrice;

public class client {
    public static void main(String []args){

        RideDetails rd=new RideDetails("20",20, 500);

        RideService rs=new RideService(new SurgeHourPrice());

        System.out.println(rs.calAmount(rd));


    }
}
