package bjyTest;

import bjyTaxi.BjyTaxiPrice;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class bjyTaxiPriceTest {

    public static double pricePerMile = 0.8;

    public static double distanceLimit = 8;

    public static double waitingPerMin = 0.25;

    public static double rate = 0.5;


    public  List<TaxiTestUse> initTestList(){
        Double[] mileList = {7.5,8.0,8.5,9.0,0.0};
        Double[] timeList = {0.0,2.0};
        int[] price = {6,7,6,7,7,8,8,8,0,1};

        List<TaxiTestUse> list = new ArrayList<>();

        for(Double mile: mileList){
            for (Double time:timeList){
                list.add(new TaxiTestUse(mile,time,0));
            }
        }

        for(int i =0;i<10;i++){
            list.get(i).setPrice(price[i]);
        }
        return  list;
    }

    @Test
    public void getTaxiPrice(){
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        List<TaxiTestUse> useList = initTestList();
        for (int i =0 ;i<useList.size();i++){
            int price = bjyTaxiPrice.getTaxiPrice(useList.get(i).getMile(),useList.get(i).getTime());
            Assert.assertEquals("result wrong no: "+i+" mile is: "+useList.get(i).getMile()+ " time is : "+useList.get(i).getTime(),useList.get(i).getPrice(),price);
        }


    }

    @Test
    public void test_time_0_mile_7_5(){
        int price = 6;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(7.5,0));

    }

    @Test
    public void test_time_2_mile_7_5(){
        int price = 7;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(7.5,2.0));
    }

    @Test
    public void test_time_0_mile_8(){
        int price = 6;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(8,0));
    }

    @Test
    public void test_time_2_mile_8(){
        int price = 7;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(8,2.0));
    }

    @Test
    public void test_time_0_mile_8_5(){
        int price = 7;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(8.5,0));
    }

    @Test
    public void test_time_2_mile_8_5(){
        int price = 8;
        BjyTaxiPrice bjyTaxiPrice = new BjyTaxiPrice();
        Assert.assertEquals("result wrong ",price,bjyTaxiPrice.getTaxiPrice(8.5,2));
    }




}
