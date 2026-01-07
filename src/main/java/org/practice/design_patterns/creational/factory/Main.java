package org.practice.design_patterns.creational.factory;

public class Main {
    public static void main(String[] args) {
        Vehicle bike = VehicleFactory.getVehicle(VehicleType.BIKE);
        bike.drive();
        Vehicle car = VehicleFactory.getVehicle(VehicleType.CAR);
        car.drive();
        Vehicle truck = VehicleFactory.getVehicle(VehicleType.TRUCK);
        truck.drive();
    }
}
