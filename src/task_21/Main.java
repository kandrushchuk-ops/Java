package task_21;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        LocalDate nowDate = LocalDate.now();
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("ru-RU"));
        String result1 = nowDate.format(formatter1);
        System.out.println("1. " + result1);


        LocalDateTime nowDateTime = LocalDateTime.now();
        DateTimeFormatter formatter2 = DateTimeFormatter
                .ofPattern("d MMMM yyyy, h:mm:ss a", Locale.ENGLISH)
                .withLocale(Locale.forLanguageTag("ru-RU"));
        String result2 = nowDateTime.format(formatter2);
        System.out.println("2. " + result2);


        String input3 = "2023-03-19 : 10:12:24 AM";
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("yyyy-MM-dd : hh:mm:ss a", Locale.ENGLISH);
        LocalDateTime result3 = LocalDateTime.parse(input3, formatter3);
        System.out.println("3. " + result3);


        String input4 = "пн 20.03.23 г. время: 15:07:28";
        DateTimeFormatter formatter4 = DateTimeFormatter
                .ofPattern("EEE dd.MM.yy 'г.' время: HH:mm:ss", Locale.forLanguageTag("ru-RU"));
        LocalDateTime result4 = LocalDateTime.parse(input4, formatter4);
        System.out.println("4. " + result4);
    }
}
