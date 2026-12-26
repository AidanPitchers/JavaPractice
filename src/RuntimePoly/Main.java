package RuntimePoly;

import java.util.Scanner;

public class Main {
    /*
    When the method that gets executed gets decided at runtime based on the actual type of object.
     */
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        Animal animal;
        String choice;
        do { System.out.print("Pick an animal(Dog or Cat): ");
            choice = scanner.nextLine().toLowerCase();
        }while((!choice.equals("dog")) && (!choice.equals("cat")));

        if (choice.equals("cat")){
            animal = new Cat() ;

            }
        else {animal = new Dog();}

        scanner.close();
        animal.speak();
    }
}
