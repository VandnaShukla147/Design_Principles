package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        circle.draw();

        Shape rectangle =  new Rectangle(4,6);
        rectangle.draw();

        Shape triangle = new Triangle(3,4   );
        triangle.draw();
    }
}
