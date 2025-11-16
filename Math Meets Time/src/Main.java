import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Day today = Day.SATURDAY;

        if (today == Day.SATURDAY || today == Day.SUNDAY) {
            System.out.println("Weekend");
        } else {
            System.out.println("Weekday");
        }



        Random rand = new Random();
        int randomNum = rand.nextInt(100) + 1;
        System.out.println("Random number (1–100): " + randomNum);



        double r = 5.2;
        double area = Math.PI * Math.pow(r, 2);
        System.out.println("Area of circle with radius " + r + " = " + area);


        double value = 45.6789;
        double rounded = Math.round(value * 100.0) / 100.0;
        System.out.println("Rounded value: " + rounded);


        LocalDate CurrentDate = LocalDate.now();
        System.out.println("Current date: " + CurrentDate);



        LocalDate after7Days = CurrentDate.plusDays(7);
        System.out.println("Date after 7 days: " + after7Days);
        boolean isLeap = CurrentDate.isLeapYear();
        System.out.println("Is current year a leap year? " + isLeap);



        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = LocalDate.of(2025, 10, 8);
        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        System.out.println("Days between " + startDate + " and " + endDate + " = " + daysBetween);


        LocalTime now = LocalTime.now();
        System.out.println("Current time: " + now);



        LocalTime newTime = now.plusHours(2).plusMinutes(30);
        System.out.println("Time after adding 2 hours 30 minutes: " + newTime);


        if (now.isBefore(LocalTime.NOON)) {
            System.out.println("It is before 12 PM.");
        } else {
            System.out.println("It is after 12 PM.");
        }



        LocalTime t1 = LocalTime.of(8, 15);
        LocalTime t2 = LocalTime.of(14, 45);
        Duration diff = Duration.between(t1, t2);
        long hours = diff.toHours();
        long minutes = diff.toMinutes() % 60;
        System.out.println("Difference between " + t1 + " and " + t2 + " = " + hours + " hours " + minutes + " minutes.");



        LocalDateTime currentDT= LocalDateTime.now();
        System.out.println("Current date & time: " + currentDT);


        LocalDateTime future = currentDT.plusDays(5).plusHours(3);
        System.out.println("After adding 5 days and 3 hours: " + future);



        LocalDateTime past = currentDT.minusWeeks(2);
        System.out.println("After subtracting 2 weeks: " + past);



        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formatted = currentDT.format(formatter);
        System.out.println("Formatted date & time: " + formatted);



    }
}