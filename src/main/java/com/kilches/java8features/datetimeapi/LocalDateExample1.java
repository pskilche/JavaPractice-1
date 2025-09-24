package com.kilches.java8features.datetimeapi;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class LocalDateExample1 {

    public static void main(String[] args) {

        //get current date and time
        LocalDate localDate = LocalDate.now();
        System.out.println(localDate);
        LocalTime localTime = LocalTime.now();
        System.out.println(localTime);

        LocalDateTime localDateTime = LocalDateTime.now();

        //Parse Date and Time
        String dateString = "2020-04-08 12:30";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime localDateTime1 = LocalDateTime.parse(dateString, dateTimeFormatter);
        System.out.println(localDateTime1);

        //format a date
        LocalDateTime myDateObj = LocalDateTime.now();
        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        String formattedDate = myDateObj.format(myFormatObj);
        System.out.println(formattedDate);


        //Measure elapsed time
        Instant start = Instant.now();
        //Measure execution time for this method
        //methodToMeasureExecutionTime();
        Instant finish = Instant.now();
        long timeElapsed = Duration.between(start, finish).toMillis();  //in millis
        System.out.println(timeElapsed);

        //Calculate Days between Two Dates
        LocalDate date1 = LocalDate.now();
        LocalDate date2 = date1.plusDays(99);
        long diffInDays = ChronoUnit.DAYS.between(date1, date2);
        System.out.println(diffInDays);

    }
}
