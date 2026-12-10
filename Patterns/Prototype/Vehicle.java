package Patterns.Prototype;

public interface Vehicle {
    Integer getId();
    Vehicle clone();
    default void isVehicle() {
        System.out.println("This is a vehicle");
    }
}