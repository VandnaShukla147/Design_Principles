package com.epam.campus;
/**
 * Abstract base class representing a drawable shape.
 * This class follows the Open-Closed Principle by allowing
 * new shapes to be added without modifying existing code.
 */
public abstract class Shape {
    private String name;

    protected Shape(String name){
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

/**
     * Draws the shape.
     * Each subclass provides its own drawing behavior.
     */
    public abstract void draw();

    protected String getName(){
        return name;
    }
    
}
