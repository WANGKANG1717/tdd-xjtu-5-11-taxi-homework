package bjyTaxi;

public class BjyTaxiPrice {

    public static double pricePerMile = 0.8;

    public static double distanceLimit = 8;

    public static double waitingPerMin = 0.25;

    public static double rate = 0.5;


    public int getTaxiPrice(double distance, double waitingTime,double pricePerMile,double distanceLimit,double waitingPerMin ,double rate ){double price = 0;
        double distancePrice = getDistancePrice(distance,distanceLimit,pricePerMile,rate);
        double waitingPrice = getWaitingPrice(waitingTime,waitingPerMin);
        price = waitingPrice+ distancePrice;
        return (int) Math.round(price);
    }

    public int getTaxiPrice(double distance, double waitingTime ){double price = 0;
        double distancePrice = getDistancePrice(distance,distanceLimit,pricePerMile,rate);
        double waitingPrice = getWaitingPrice(waitingTime,waitingPerMin);
        price = waitingPrice+ distancePrice;
        return (int) Math.round(price);
    }

    private double getWaitingPrice(double waitingTime, double waitingPerMin) {
        if(waitingTime!=0){
            return waitingTime * waitingPerMin;
        }else {
            return 0;
        }
    }

    private double getDistancePrice(double distance, double distanceLimit, double pricePerMile, double rate) {
        if(distance <= distanceLimit){
            return pricePerMile*distance;
        }else {
            return pricePerMile*distanceLimit + (distance-distanceLimit)*(pricePerMile*rate+pricePerMile);
        }
    }

    public static void main(String[] args) {
        System.out.println(new BjyTaxiPrice().getTaxiPrice(7.5,0,pricePerMile,distanceLimit,waitingPerMin,rate));
    }
}
