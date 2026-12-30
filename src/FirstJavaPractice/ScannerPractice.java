package FirstJavaPractice;
import java.util.Scanner;

public class ScannerPractice {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // takes whole line
        //scanner.next() will only take the first string before a space

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        /*
        This is for if we collect a string after an int or double
        This prevents errors of collecting the "\n" as a string
        */

        System.out.print("Enter your grade: ");
        double grade = scanner.nextDouble();

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("You grade is " + grade);

        scanner.close();
    }
}
