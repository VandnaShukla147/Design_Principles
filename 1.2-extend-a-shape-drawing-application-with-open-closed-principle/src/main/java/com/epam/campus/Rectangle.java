package com.epam.campus;

public class Rectangle extends Shape{

    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super("rectangle"); 
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }
        this.width = width;
        this.height = height;
    }
    @Override
    public void draw(){
        System.out.println("Drawing a rectangle");
    }    
}
