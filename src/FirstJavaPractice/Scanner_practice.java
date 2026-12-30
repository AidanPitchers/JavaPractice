package FirstJavaPractice;
import java.util.Scanner;
public class Scanner_practice {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();// only takes the first "word" before space

        System.out.print("Describe yourself: ");
        String desc = scanner.nextLine();// takes the whole line

        System.out.print("How old are you: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter your fav animal: ");
        String animal = scanner.nextLine();// only takes the first "word" before space

        System.out.println("animal = " + animal);
        System.out.println("age = " + age);
        System.out.println("desc = " + desc);
        System.out.println("name = " + name);



        scanner.close();
    }
}
