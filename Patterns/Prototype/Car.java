package Patterns.Prototype;

import Patterns.Prototype.Vehicle;

public class Car implements Vehicle {
    private Integer id;
    public Car() {
        this.id = (int)(Math.random() * 1000);
    }
    public Car(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return this.id;
    }
    public Car clone() {
        return new Car(this.id);
    }
}