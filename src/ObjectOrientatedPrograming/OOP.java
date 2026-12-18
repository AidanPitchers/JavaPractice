package ObjectOrientatedPrograming;

public class OOP {
    public static void main() {
        Car car1 = new Car();
        Car car2 = new Car();
        car1.Start();
        car1.model = "GTI";
        System.out.println("car.make = " + car1.make);
        System.out.println("car.model = " + car1.model);
        System.out.println("car.isRunning = " + car1.isRunning);
        System.out.println("car.year = " + car1.year);
        car1.Drive();
        car1.Reverse();


    }




}
