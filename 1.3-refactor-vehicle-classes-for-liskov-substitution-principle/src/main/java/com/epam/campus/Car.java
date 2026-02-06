package com.epam.campus;

public class Car extends Vehicle {

    public Car(String model){
        super("Car", model);
    }

    @Override
    public void startEngine(){
        System.out.println("Car engine of " + getModel() + "starts");
    }
    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped for " + getModel());
    }
}