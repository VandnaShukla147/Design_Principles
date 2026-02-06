        package com.epam.campus;

        public class Triangle extends Shape{

        private double base;
        private double height;

        public Triangle(double base, double height) {
            super("triangle");
            if (base <= 0 || height <= 0) {
                throw new IllegalArgumentException("Base and height must be positive");
            }
            this.base = base;
            this.height = height;
        }
            @Override
            public void draw(){
                System.out.println("Drawing a Triangle");
            
        }
    }
