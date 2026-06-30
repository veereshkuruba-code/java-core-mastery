package com.example.corejava.java8_05;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * =========================================================
 * Topic: Collectors Example
 * =========================================================
 *
 * 1. Definition
 *
 * Collectors is a utility class provided in
 * java.util.stream package.
 *
 * It is mainly used with collect() terminal
 * operation to transform Stream results into
 * collections or summarized results.
 *
 * Package:
 *
 * java.util.stream.Collectors
 *
 * 2. Real-world Example
 *
 * Consider Employee Data.
 *
 * Requirements:
 *
 * - Convert employees to List
 * - Convert employees to Set
 * - Group employees by department
 * - Count employees
 * - Join employee names
 *
 * Collectors helps perform these operations easily.
 *
 * 3. Important Notes
 *
 * Common Collectors:
 *
 * toList()
 * toSet()
 * toMap()
 * groupingBy()
 * partitioningBy()
 * joining()
 * counting()
 * mapping()
 *
 * Collectors are mostly used after:
 *
 * filter()
 * map()
 * sorted()
 *
 * 4. Interview Questions
 *
 * Q1: What is Collectors?
 *
 * Answer:
 * Utility class used to collect Stream results.
 *
 * Q2: Which terminal operation uses Collectors?
 *
 * Answer:
 *
 * collect()
 *
 * Q3: Difference between toList() and toSet()?
 *
 * Answer:
 *
 * toList()
 * - Allows duplicates
 *
 * toSet()
 * - Removes duplicates
 *
 * Q4: What does groupingBy() do?
 *
 * Answer:
 *
 * Groups elements based on a key.
 *
 * Q5: What does partitioningBy() do?
 *
 * Answer:
 *
 * Splits data into two groups:
 *
 * true
 * false
 *
 * 5. Internal Working
 *
 * Collection
 *      |
 * stream()
 *      |
 * filter()
 *      |
 * collect()
 *      |
 * Collectors
 *      |
 * Result
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * Stream
 *      |
 * collect()
 *      |
 * Collectors
 *      |
 * List / Set / Map
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * toList()          -> O(n)
 * toSet()           -> O(n)
 * groupingBy()      -> O(n)
 * counting()        -> O(n)
 * joining()         -> O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Collectors is a Terminal Operation.
 *
 * False.
 *
 * collect() is Terminal Operation.
 *
 * Trap 2:
 * toSet() preserves duplicates.
 *
 * False.
 *
 * Trap 3:
 * groupingBy() returns List.
 *
 * False.
 *
 * Returns Map.
 *
 * Trap 4:
 * partitioningBy() can create many groups.
 *
 * False.
 *
 * Only true/false groups.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - toList()
 * - toSet()
 * - groupingBy()
 * - partitioningBy()
 * - counting()
 * - joining()
 *
 * 10. Output
 *
 * Even Numbers List
 * [10, 6, 344, 100]
 *
 * Unique Numbers Set
 * [...]
 *
 * Group By Even/Odd
 * {false=[...], true=[...]}
 *
 * Count = 11
 *
 * Joined = Java, Spring, Docker
 *
 * =========================================================
 */
public class CollectorsExample {

    public static void main(String[] args) {

        List<Integer> integerList = Arrays.asList(
                10, 9, 5, 1, 3, 6, 69,
                55, 4, 344, 100 ,100
        );

        List<Integer> evenNumbers =
                integerList.stream()
                        .filter(num -> num % 2 == 0)
                        .collect(Collectors.toList());

        System.out.println("Even Numbers List");
        System.out.println(evenNumbers);

        Set<Integer> uniqueNumbers =
                integerList.stream()
                        .collect(Collectors.toSet());

        System.out.println("\nUnique Numbers Set");
        System.out.println(uniqueNumbers);

        Map<Boolean, List<Integer>> evenOddMap =
                integerList.stream()
                        .collect(
                                Collectors.partitioningBy(
                                        num -> num % 2 == 0
                                )
                        );

        System.out.println("\nGroup By Even/Odd");
        System.out.println(evenOddMap);

        Long count =
                integerList.stream()
                        .collect(Collectors.counting());

        System.out.println("\nCount = " + count);

        List<String> technologies =
                Arrays.asList(
                        "Java",
                        "Spring",
                        "Docker"
                );

        String joined =
                technologies.stream()
                        .collect(
                                Collectors.joining(", ")
                        );

        System.out.println("\nJoined = " + joined);

        Map<Integer, List<Integer>> groupedByNumber =
                integerList.stream()
                        .collect(
                                Collectors.groupingBy(
                                        number -> number
                                )
                        );

        System.out.println("\nGrouping By Number");
        System.out.println(groupedByNumber);

        System.out.println("====================================================");
        List<Integer> integerList1 = Arrays.asList(2, 4, 6, 8, 10, 12, 14, 16, 1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 2, 4, 6, 2, 4, 6, 1, 3, 10, 11, 20, 30, 50, 100);

        System.out.println("Collectors.toList() even number ");
        System.out.println(integerList1.stream().filter(num->num%2==0).collect(Collectors.toList()));
        System.out.println("Collectos.toSet() unique elements ");
        System.out.println(integerList1.stream().collect(Collectors.toSet()));

        System.out.println("even or odd map ");
        System.out.println(integerList1.stream().collect(Collectors.partitioningBy(num->num %2==0)));
        Map<Boolean, List<Integer>> collect = integerList1.stream().collect(Collectors.partitioningBy(num -> num % 2 == 0));
        collect.get(true).stream().forEach(System.out::println);

        System.out.println("counting");


    }
}