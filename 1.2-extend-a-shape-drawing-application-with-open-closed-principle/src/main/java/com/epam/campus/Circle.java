package com.epam.campus;

public class Circle extends Shape {
    
    private double radius;

    public Circle(double radius) {
        super("cirlce");
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }

    @Override
    public void draw(){
        System.out.println("Drawing a circle");
    }
    
}
