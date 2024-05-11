package bjyTest;

import bjyTaxi.BjyTaxiPrice;
import org.junit.Test;

import static org.junit.Assert.*;

public class bjyTaxiPriceTest {

    @Test
    public void getTaxiPrice(){
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        System.out.println("price is :"+bjyTaxiPrice.getTaxiPrice(11.0,2.0));
    }
}
