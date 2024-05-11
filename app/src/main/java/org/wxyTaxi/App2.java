package org.wxyTaxi;

public class App2 {
    public String getGreeting2() {
        return "Hello World!";
    }

    // Calculate base fare based on distance
    public double calculateBaseFare(double distance) {
        double baseRate = 0.8;
        double longDistanceRate = 1.2;
        if (distance <= 8) {
            return distance * baseRate;
        } else {
            return 8 * baseRate + (distance - 8) * longDistanceRate;
        }
    }

    // Calculate fare considering waiting time
    public double calculateFare(double distance, int waitingTime) {
        double fare = calculateBaseFare(distance);
        double waitingRate = 0.25;
        fare += waitingTime * waitingRate;
        return fare; // Round to the nearest whole number for simplicity
    }

    public double calculateFareWithRound(double distance, int waitingTime) {
        double fare = calculateFare(distance, waitingTime);
        return Math.round(fare); // Round to 2 decimal places for simplicity
    }

    public static void main(String[] args) {
        App2 taxiApp = new App2();
        
    }
}
