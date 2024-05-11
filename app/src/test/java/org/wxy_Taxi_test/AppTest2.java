package org.wxy_Taxi_test;

import org.wxyTaxi.App2;
import org.junit.Test;

import static org.junit.Assert.*;

public class AppTest2 {
    App2 taxiApp = new App2(); // Reuse taxiApp across tests

    @Test
    public void appHasAGreeting() {
        assertNotNull("app should have a greeting", taxiApp.getGreeting2());
    }

    //todo:5km without waiting
    @Test
    public void fare_within_8km() {
        double fare = taxiApp.calculateBaseFare(5); // 5 km, no waiting
        assertEquals(4.0, fare, 0.0); // 5 km * 0.8 per km = 4.0
    }

    //todo:10km without waiting
    @Test
    public void fare_over_8km() {
        double fare = taxiApp.calculateBaseFare(10); // 10 km, no waiting
        assertEquals(8 * 0.8 + 2 * 1.2, fare, 0.0);
    }

    //todo:3km with 10 waiting
    @Test
    public void fare_with_waiting_time() {
        double fare = taxiApp.calculateFare(3, 10); // 3 km, 10 minutes waiting
        assertEquals(3 * 0.8 + 10 * 0.25, fare, 0.0); // Include waiting charges
    }

    // TODO: round fare to nearest whole number
    @Test
    public void rounding_fare() {
        double fare = taxiApp.calculateFareWithRound(2.7, 5); // 2.7 km, 5 minutes waiting
        assertEquals(Math.round(2.7 * 0.8 + 5 * 0.25), fare, 0.0); // Round result to nearest whole number
    }
}
