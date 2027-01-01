package Enum;

import java.util.Scanner;

public class Main {
    public static void main() {
        /*
        Enums = (Enumerations) A special kind of class that
                 represents a fixed set of constants.
                 They improve code readability and are easy to maintain.
                 More efficient with switches when comparing Strings.
         */
        Scanner scanner = new Scanner(System.in);
        System.out.print("What day is it today: ");
        String response = scanner.nextLine().toUpperCase();
        try{
            Day day = Day.valueOf(response);
            switch (day){
                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("It is a weekday");
                case SATURDAY,
                     SUNDAY -> System.out.println("Today is a weekend");

            }
        }
        catch(IllegalArgumentException E) {
            System.out.println(E + ": Enter a valid day");
        }
        scanner.close();
    }
}
