package TimeDate;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CustomDateFormatter {
    public static void main() {
        LocalDate date = LocalDate.of(2024,1,1);
        System.out.println(date);

        LocalDateTime dateTime = LocalDateTime.of(2024,12,25, 12,0);
        System.out.println("dateTime = " + dateTime.toLocalDate() + " " + dateTime.toLocalTime());

        if (dateTime.toLocalDate().isBefore(date)){
            System.out.println(dateTime.toLocalDate() + " is before " + date);
        }
        else if (dateTime.toLocalDate().isAfter(date)){
            System.out.println(dateTime.toLocalDate() + " is after " + date);
        }
        else System.out.println("They are equal");
    }
}
