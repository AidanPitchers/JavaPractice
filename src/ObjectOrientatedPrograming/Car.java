package ObjectOrientatedPrograming;

public class Car {
    String make = "VW";
    int year = 2020;
    boolean isRunning = false;
    String model = "Polo";

    void Start(){
        isRunning = true;
    }
    void Stop(){
        isRunning = false;
    }
    void Drive(){
        System.out.println("Your car is in drive");
    }
    void Reverse(){
        System.out.println("Your car is in reverse");
    }
}
