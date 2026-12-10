import Patterns.Prototype.Car;

public class Playground {
    public static void main(String[] args) {
        Car car = new Car();
        car.isVehicle();
        System.out.println(car.getId());
    }
}
