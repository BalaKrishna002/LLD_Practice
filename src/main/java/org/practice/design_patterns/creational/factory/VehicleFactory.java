package org.practice.design_patterns.creational.factory;

public class VehicleFactory {
    public static Vehicle getVehicle(VehicleType vehicleType){
        return switch (vehicleType) {
            case CAR -> new Car();
            case BIKE -> new Bike();
            case TRUCK -> new Truck();
        };
    }
}
