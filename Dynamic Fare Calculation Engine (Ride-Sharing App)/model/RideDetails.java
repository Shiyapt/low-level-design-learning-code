package model;
public class RideDetails {
    private String distanceKm;
    private double durationTime;
    private double baseFare;

    public RideDetails (String distanceKm,double durationTime,double baseFare){
        this.distanceKm=distanceKm;
        this.durationTime=durationTime;
        this.baseFare=baseFare;
    }


    public double getBaseFare() {
        return baseFare;
    }

    public String getDistanceKm() {
        return distanceKm;
    }

    public double getDurationTime() {
        return durationTime;
    }
}
