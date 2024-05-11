package wqkTest;

import wqkTaxi.WqkTaxiPrice;
import org.junit.Test;

public class WqkTaxiPriceTest {

    @Test
    public void getTaxiPrice() {
        WqkTaxiPrice bjyTaxiPrice = new WqkTaxiPrice();
        System.out.println(bjyTaxiPrice.getTaxiPrice(11.0, 2.0));
    }
}
