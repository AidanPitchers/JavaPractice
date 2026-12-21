package Abstract;

public class Main {
    public static void main() {
        /*
        abstract = To define abstract classes and methods.
                   Its the process of hiding implementation details
                   and showing only the essential features
                   They cannot be instantiated directly
                   Can contain 'abstract' methods (must be implemented)
                   can contain 'concrete' methods (inherited)
         */
        Circle circle1 = new Circle(3);
        Circle circle2 = new Circle(4);
        Circle circle3 = new Circle(5);
        Triangle triangle = new Triangle(3,4);

        System.out.println("circle1 = " + circle1);
        System.out.println("circle2 = " + circle2);
        System.out.println("circle3.area() = " + circle3.area());
        circle1.display();
        System.out.println("triangle= " + triangle.area());


            }
}
