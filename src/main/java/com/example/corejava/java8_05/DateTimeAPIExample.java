package com.example.corejava.java8_05;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * =========================================================
 * Topic: Date Time API Example
 * =========================================================
 *
 * 1. Definition
 *
 * Java 8 introduced a new Date and Time API under
 * java.time package.
 *
 * The old Date and Calendar APIs had many issues:
 *
 * - Mutable
 * - Not Thread Safe
 * - Complex API Design
 *
 * Java 8 Date Time API is:
 *
 * - Immutable
 * - Thread Safe
 * - Easy to Use
 *
 * 2. Real-world Example
 *
 * Common Applications:
 *
 * - Age Calculation
 * - Order Expiry Date
 * - Booking Systems
 * - Flight Schedules
 * - Payment Due Dates
 *
 * 3. Important Notes
 *
 * Common Classes:
 *
 * LocalDate
 * LocalTime
 * LocalDateTime
 * Period
 * Duration
 * DateTimeFormatter
 *
 * Package:
 *
 * java.time
 *
 * 4. Interview Questions
 *
 * Q1: Why was new Date Time API introduced?
 *
 * Answer:
 *
 * To overcome limitations of Date and Calendar.
 *
 * Q2: Is LocalDate mutable?
 *
 * Answer:
 *
 * No.
 *
 * It is immutable.
 *
 * Q3: Is LocalDate thread-safe?
 *
 * Answer:
 *
 * Yes.
 *
 * Q4: Difference between Period and Duration?
 *
 * Answer:
 *
 * Period:
 * - Date based
 * - Years, Months, Days
 *
 * Duration:
 * - Time based
 * - Hours, Minutes, Seconds
 *
 * Q5: Difference between LocalDate and LocalDateTime?
 *
 * Answer:
 *
 * LocalDate
 * - Date only
 *
 * LocalDateTime
 * - Date + Time
 *
 * 5. Internal Working
 *
 * Current Date
 *      |
 * LocalDate.now()
 *
 * Current Time
 *      |
 * LocalTime.now()
 *
 * Current Date Time
 *      |
 * LocalDateTime.now()
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -------------------------------------
 *
 * LocalDate
 *      |
 * 2025-08-06
 *
 * LocalTime
 *      |
 * 10:30:20
 *
 * LocalDateTime
 *      |
 * 2025-08-06T10:30:20
 *
 * -------------------------------------
 *
 * Objects are immutable.
 *
 * 7. Time Complexity
 *
 * now()          -> O(1)
 * plusDays()     -> O(1)
 * minusDays()    -> O(1)
 * format()       -> O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * LocalDate is mutable.
 *
 * False.
 *
 * Trap 2:
 * Date API is thread-safe.
 *
 * False.
 *
 * Trap 3:
 * Period and Duration are same.
 *
 * False.
 *
 * Trap 4:
 * plusDays() modifies original object.
 *
 * False.
 *
 * New object is created.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - LocalDate
 * - LocalTime
 * - LocalDateTime
 * - Period
 * - Duration
 * - DateTimeFormatter
 *
 * 10. Output
 *
 * Current Date : 2025-08-06
 * Current Time : 10:30:20
 * Current Date Time : 2025-08-06T10:30:20
 *
 * Age Years : 25
 *
 * Duration Hours : 5
 *
 * Formatted Date :
 * 06-Aug-2025
 *
 * =========================================================
 */
public class DateTimeAPIExample {

    public static void main(String[] args) {

        LocalDate currentDate = LocalDate.now();

        LocalTime currentTime = LocalTime.now();

        LocalDateTime currentDateTime =
                LocalDateTime.now();

        System.out.println(
                "Current Date : " + currentDate);

        System.out.println(
                "Current Time : " + currentTime);

        System.out.println(
                "Current Date Time : "
                        + currentDateTime);

        LocalDate birthDate =
                LocalDate.of(2000, 1, 1);

        Period age =
                Period.between(
                        birthDate,
                        currentDate
                );

        System.out.println(
                "\nAge Years : "
                        + age.getYears());

        LocalTime startTime =
                LocalTime.of(10, 0);

        LocalTime endTime =
                LocalTime.of(15, 0);

        Duration duration =
                Duration.between(
                        startTime,
                        endTime
                );

        System.out.println(
                "\nDuration Hours : "
                        + duration.toHours());

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MMM-yyyy"
                );

        String formattedDate =
                currentDate.format(formatter);

        System.out.println(
                "\nFormatted Date :");

        System.out.println(formattedDate);
    }
}