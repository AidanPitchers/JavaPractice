package Composition;

public class Main {
    public static void main() {
        /*
        Composition = Represents a "part-of" relationship between objects.
                      For example, an Engine is "part of" a Car.
                      Allows complex objects to be constructed from smaller objects.
         */

        Car car = new Car("BMW", 2024,"V12");
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);
        car.Start();
    }
}
