package FirstJavaPractice;

import java.util.Scanner;
public class MathClasses {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        //System.out.println(Math.PI);
        //System.out.println(Math.E);
        //System.out.println(Math.abs(-2)); // 2 it just makes any neg a pos
        //System.out.println(Math.round(Math.PI));
        System.out.println(Math.ceil(Math.PI));

        double side1 = 0;
        double side2 = 0;
        System.out.println("Enter the first side");
        side1 = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the second side");
        side2 = scanner.nextDouble();
        scanner.nextLine();
        double hyp = Math.sqrt((Math.pow(side1,2) + Math.pow(side2,2)));
        System.out.println("hyp = " + hyp);

        
    }
}
