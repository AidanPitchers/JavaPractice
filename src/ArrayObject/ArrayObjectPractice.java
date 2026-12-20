package ArrayObject;

public class ArrayObjectPractice {
    public static void main() {
        Car car1 = new Car("VW", "Blue");
        Car car2 = new Car("BMW", "White");
        Car car3 = new Car("Mercedes", "White");

        Car[] cars = {car1,car2,car3};
        for(int i = 0; i < cars.length;i++){ //for(Car car:cars)...
            cars[i].drive();
            System.out.println();
        }

    }
}
