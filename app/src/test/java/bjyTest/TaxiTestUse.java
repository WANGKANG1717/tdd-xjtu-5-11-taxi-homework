package bjyTest;

public class TaxiTestUse {

    private double mile;

    private double time;

    private int price;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }


    public TaxiTestUse(double mile, double time, int price) {
        this.mile = mile;
        this.time = time;
        this.price = price;
    }

    public double getMile() {
        return mile;
    }

    public void setMile(double mile) {
        this.mile = mile;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }
}
