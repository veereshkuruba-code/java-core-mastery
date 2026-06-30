package com.example.corejava.java8_05;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * =========================================================
 * Topic: Stream Intermediate Operations Example
 * =========================================================
 *
 * 1. Definition
 *
 * Intermediate Operations are operations that
 * transform a Stream and return another Stream.
 *
 * They are lazy in nature.
 *
 * Execution does not happen immediately.
 *
 * Processing starts only when a terminal
 * operation is invoked.
 *
 * 2. Real-world Example
 *
 * Consider an Employee Database.
 *
 * Requirements:
 *
 * - Filter active employees
 * - Remove duplicates
 * - Sort employees
 * - Limit results
 *
 * Each step represents an intermediate operation.
 *
 * 3. Important Notes
 *
 * Intermediate Operations:
 *
 * filter()
 * map()
 * flatMap()
 * distinct()
 * sorted()
 * limit()
 * skip()
 * peek()
 *
 * Characteristics:
 *
 * - Lazy
 * - Returns Stream
 * - Can be chained
 *
 * 4. Interview Questions
 *
 * Q1: What are Intermediate Operations?
 *
 * Answer:
 * Operations that return another Stream and
 * execute lazily.
 *
 * Q2: Why are they called lazy?
 *
 * Answer:
 * They execute only when a terminal operation
 * is invoked.
 *
 * Q3: Do Intermediate Operations return results?
 *
 * Answer:
 * No.
 *
 * They return another Stream.
 *
 * Q4: Can multiple Intermediate Operations
 * be chained?
 *
 * Answer:
 * Yes.
 *
 * Q5: Name important Intermediate Operations.
 *
 * Answer:
 *
 * filter()
 * map()
 * flatMap()
 * distinct()
 * sorted()
 * limit()
 * skip()
 * peek()
 *
 * 5. Internal Working
 *
 * Source
 *   |
 * filter()
 *   |
 * map()
 *   |
 * sorted()
 *   |
 * Terminal Operation
 *
 * Until terminal operation is called,
 * no processing occurs.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * --------------------------------------
 *
 * Collection
 *      |
 *      v
 * Stream Pipeline
 *
 * filter()
 * map()
 * distinct()
 * sorted()
 *
 * --------------------------------------
 *
 * Execution starts only when terminal
 * operation is reached.
 *
 * 7. Time Complexity
 *
 * filter()      -> O(n)
 * map()         -> O(n)
 * distinct()    -> O(n)
 * sorted()      -> O(n log n)
 * limit()       -> O(1)
 * skip()        -> O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Intermediate operations execute immediately.
 *
 * False.
 *
 * Trap 2:
 * map() modifies original collection.
 *
 * False.
 *
 * Trap 3:
 * distinct() sorts elements.
 *
 * False.
 *
 * Trap 4:
 * filter() returns List.
 *
 * False.
 *
 * Returns Stream.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - filter()
 * - map()
 * - distinct()
 * - sorted()
 * - limit()
 * - skip()
 * - flatMap()
 *
 * 10. Output
 *
 * Filter + Map
 * 60
 * 80
 * 100
 *
 * Distinct + Sorted
 * 10
 * 20
 * 30
 * 40
 * 50
 *
 * Limit
 * 10
 * 20
 * 30
 *
 * Skip
 * 30
 * 40
 * 50
 *
 * FlatMap
 * Java
 * Spring
 * Docker
 * Kubernetes
 *
 * =========================================================
 */
public class StreamIntermediateOperationsExample {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(
                        10, 20, 30, 40, 50,
                        20, 30
                );

        System.out.println("Filter + Map");

        numbers.stream()
                .filter(number -> number > 20)
                .map(number -> number * 2)
                .forEach(System.out::println);

        System.out.println("\nDistinct + Sorted");

        numbers.stream()
                .distinct()
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nLimit");

        numbers.stream()
                .limit(3)
                .forEach(System.out::println);

        System.out.println("\nSkip");

        numbers.stream()
                .skip(2)
                .distinct()
                .forEach(System.out::println);

        System.out.println("\nFlatMap");

        List<List<String>> technologies =
                Arrays.asList(
                        Arrays.asList("Java", "Spring"),
                        Arrays.asList("Docker", "Kubernetes")
                );

        technologies.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);

        System.out.println("==============================");

        List<Integer> integerList = Arrays.asList(10, 9, 5, 1, 3, 6, 69, 3, 3, 2, 55, 69, 2, 2, 4, 4, 3, 344, 4, 4, 3, 2, 100);

        integerList.stream()
                .filter(num->num>10)
                .map(num->num*2)
                .forEach(System.out::println);
        System.out.println("---");
        integerList.stream().distinct().sorted().forEach(System.out::println);
        System.out.println("skip");
        integerList.stream().skip(10).forEach(System.out::println);
        System.out.println("--- limit");
        integerList.stream().limit(5).forEach(System.out::println);
        System.out.println("--- limit by sort");
        integerList.stream().sorted().limit(5).forEach(System.out::println);
        System.out.println("--- limit by desc");
        integerList.stream().sorted(Comparator.reverseOrder()).limit(5).forEach(System.out::println);

        List<List<String>> list = Arrays.asList(
                Arrays.asList("veeresh", "java"), Arrays.asList("veeresh2", "java2")
        );
        System.out.println("flat-map");

        list.stream().flatMap(List::stream).forEach(System.out::println);
    }


}