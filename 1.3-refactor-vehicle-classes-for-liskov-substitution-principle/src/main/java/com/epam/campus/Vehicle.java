package com.epam.campus;

public abstract class Vehicle {
    
/**
 * Abstract base class representing a generic vehicle.
 * 
 * This class defines common properties and behaviors for all vehicles,
 * such as starting and stopping the engine. It is designed to be extended
 * by specific vehicle types while following the Liskov Substitution Principle.
 */
    
    private String type;
    private String model;
    
    /**
     * Constructs a Vehicle with the specified type and model.
     *
     * @param type  the type of the vehicle (e.g., Car, ElectricCar)
     * @param model the model name of the vehicle
     * @throws IllegalArgumentException if type or model is null or model is empty
     */
    
    protected Vehicle(String type, String model){
        if(type == null || model == null){
            throw new IllegalArgumentException("Type and model cannot be null");
        }
        this.type = type;
        if(model.isEmpty()){
            throw new IllegalArgumentException("Model cannot be empty");
        }
        this.model = model;
    }

    /**
     * Returns the type of the vehicle.
     *
     * @return vehicle type
     */
    public String getType(){
        return type;
    }
    public String getModel(){
        return model;
    }
    public void startEngine(){
        System.out.println("Engine started for " + type + " " + model);
    }
    public void stopEngine(){
        System.out.println("Engine stopped for " + type + " " + model);
    }
    
}
