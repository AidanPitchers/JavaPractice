package Interface;

public class Main {
    /*
    Interface = A blueprint for a class that specifies a set of abstract methods
                that implementing classes MUST define
                Supports multiple inheritance-like behavior.
     */
    public static void main() {
        Rabbit rabbit = new Rabbit();
        Fish fish = new Fish();
        Hawk hawk = new Hawk();
        rabbit.flee();
        fish.flee();
        hawk.hunt();
    }
}
