package Polymorphism;

public class Main {
    /*
    Polymorphism - objects can identify as other objects
                   Objects can be treated as objects of a common superclass
     */
        public static void main() {
            Boat boat = new Boat();
            Car car = new Car();
            Bicycle bicycle = new Bicycle();


            Vehicle[] vehicles = {car,bicycle,car};
            for(Vehicle vehicle: vehicles){
                vehicle.go();
            }

        }
}
