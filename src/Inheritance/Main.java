package Inheritance;

public class Main {
    public static void main() {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Animal animal = new Animal();
        System.out.println("cat.isAlive = " + cat.isAlive);
        System.out.println("cat.isAlive = " + dog.isAlive);
        System.out.println("cat.isAlive = " + animal.isAlive);

    }
}