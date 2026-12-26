package SetAndGet;

public class Main {
    public static void main() {
        /*
        Setters and getters help project object data and add rules for accessing or modifying them.
        GETTERS = Methods that make a field readable
        SETTERS = Methods that make a field writable
         */
        Car car = new Car("Polo", "VW", 2005);
        //car.make = "BMW" changed make to private making it unaccessable
       //Cant do this either: System.out.println("car.model + car.make + car.year = " + car.model+" " + car.make+" " + car.year);
        car.setYear(2026);
        System.out.printf("car.getMake() = %s + car.getYear() = %d + car.getModel() = %s" , car.getMake() , car.getYear() , car.getModel());
    }
}
