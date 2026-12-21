package ToString;

public class Main {
    /*
    .toString() = Method inherited from the Object class.
                  Used to return a string representation of an object.
                  By default, it returns a hash code as a unique identifier.
                  It can be overridden to provide meaningful details.
     */
    public static void main() {
        Car car1 = new Car("BMW", "M4", 2026, "White");
        Car car2 = new Car("BMW", "M3", 2026, "Red");

        System.out.println("car = " + car1);
        System.out.println("car = " + car2);

    }
}
