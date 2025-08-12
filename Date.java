// Java does not have a built-in Date class, but we can import the java.time package to work with the date and time API. 
// The package includes many date and time classes.
// LocalDate	        -->  Represents a date (year, month, day (yyyy-MM-dd))
// LocalTime	        -->  Represents a time (hour, minute, second and nanoseconds (HH-mm-ss-ns))
// LocalDateTime      -->  Represents both a date and a time (yyyy-MM-dd-HH-mm-ss-ns)
// DateTimeFormatter  -->  Formatter for displaying and parsing date-time objects
// import java.time.*;
// public class Date {
//               public static void main(String[] args) {
//                             LocalDate date = LocalDate.now();
//                             LocalTime time = LocalTime.now();
//                             LocalDateTime dt = LocalDateTime.now();
//                             System.out.println(date+"\n"+time+"\n"+dt);
//               }
// }
// 
// Formatting Date and Time
// You can use the DateTimeFormatter class with the ofPattern() method in the same package to format or parse date-time objects
//
// You can define custom formats using pattern letters. Common pattern symbols include:
// yyyy: Year (4 digits, e.g., 2025)
// MM: Month in 2 digits (e.g., 06)
// MMM: Month in 3 letters (e.g., Jun)
// MMMM: Full month name (e.g., June)
// dd: Day in 2 digits (e.g., 18)
// EEE: Day name in 3 letters (e.g., Wed)
// EEEE: Full day name (e.g., Wednesday)
// HH: Hour in 24-hour format (00-23, e.g., 13)
// hh: Hour in 12-hour format (01-12, e.g., 01)
// mm: Minutes (e.g., 47)
// ss: Seconds (e.g., 00)
// a: AM/PM marker (e.g., PM)
// z: Time zone name (e.g., IST)
// Z: Time zone offset (e.g., +0530)
//
import java.time.*;
import java.time.format.DateTimeFormatter;
public class Date {
              public static void main(String[] args) {
                            LocalDate date = LocalDate.now();
                            LocalTime time = LocalTime.now();
                            LocalDateTime dt = LocalDateTime.now();
                            System.out.println(date+"\n"+time+"\n"+dt);
                            DateTimeFormatter ob = DateTimeFormatter.ofPattern("dd:MM:yyyy hh:mm:ss a");
                            System.out.println(ob.format(dt));
              }
}

