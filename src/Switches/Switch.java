package Switches;

import java.util.Scanner;


public class Switch {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("What day is today: ");
        String day = scanner.nextLine();


        switch (day){
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"
                    ->System.out.printf("%s is a weekday",day);
            case "Saturday", "Sunday" ->System.out.printf("%s is the weekend",day);
            default -> System.out.printf("%s doesnt exist", day);
        }
        scanner.close();
    }
}
