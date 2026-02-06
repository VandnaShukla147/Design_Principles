package com.epam.campus;

public class ElectricCar extends Vehicle{
    public ElectricCar(String model){
        super("ElectricCar" , model);
    }

    @Override
    public void startEngine(){
        System.out.println("Electric car's silent battery started for" + getModel());
    }
    @Override
    public void stopEngine() {
        System.out.println("Electric Car's engine stopped for " + getModel());
    }

}