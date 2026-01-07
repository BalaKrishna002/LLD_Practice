package org.practice.design_patterns.creational.factory;

public class Car implements Vehicle{
    @Override
    public void drive() {
        System.out.println("Driving a car!");
    }
}
