package TimeDate;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main() {


        // How to work with dates and times using java
        // (LocalDate, LocalTime, LocalDataTime, UTC timestamp)

        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter UKformatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        DateTimeFormatter USformatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");

        Instant instantdate = Instant.now();
        System.out.println("localDate.getDayOfMonth()= " + localDate.getDayOfMonth());
        System.out.println("localTime= " + localTime);
        //created in december
        System.out.println("There are " + (localDate.lengthOfMonth() - localDate.getDayOfMonth())+ " day/s until the new year");
        System.out.println(localDateTime);
        System.out.println(instantdate + " in UTC");

        System.out.println(localDateTime.toLocalDate() + " " + localDateTime.toLocalTime());

        System.out.println("----Formatter----");

        String newDateTime = localDateTime.format(UKformatter);
        System.out.println(newDateTime);
    }
}
