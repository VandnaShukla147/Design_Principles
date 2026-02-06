package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Vehicle a1 = new Car("Mecedes");
        Vehicle a2 = new ElectricCar("Audi");

        a1.startEngine();
        a1.stopEngine();

        a2.startEngine();
        a2.stopEngine();    
    }
}
