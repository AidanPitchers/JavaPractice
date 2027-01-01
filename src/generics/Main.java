package generics;

public class Main {
    public static void main() {
        /*
        Generics = A concept where you can write a class, interface, or method
        that is compatible with different data types.
        <T>I type parameter (placeholder that gets replaced with a real type)
        <String> type argument (specifies the type)
         */
        Box<String> box = new Box<>();
        Product<String,Double> product1 = new Product<>("apple",0.5); //Double is capital cannot be primitive
        Product<String,Integer> product2 = new Product<>("ticket",3); //Double is capital cannot be primitive
        box.setItem("Banana");
        System.out.println(box.getItem());
        System.out.println(product1.getItem() + " " + product1.getPrice());
        System.out.println(product2.getItem() + " " + product2.getPrice());


    }
}
