package SetAndGet;

public class Car {
    private String model;
    private final String make;// extra security makes sure it cant be changed.
    private int year;
    Car(String model, String make, int year){
        this.model = model;
        this.make = make;
        this.year = year;

    }
    String getModel(){
        return this.model;
    }
    String getMake(){
        return this.make;
    }
    int getYear(){
        return this.year;
    }

    void setModel(String model){
        this.model = model;
    }

    void setYear(int year){
        this.year = year;
    }
}
