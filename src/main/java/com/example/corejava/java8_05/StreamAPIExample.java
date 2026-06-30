package com.example.corejava.java8_05;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * =========================================================
 * Topic: Stream API Example
 * =========================================================
 *
 * 1. Definition
 *
 * Stream API was introduced in Java 8 to process
 * collections in a functional and declarative way.
 *
 * A Stream is not a data structure.
 *
 * It is a sequence of elements that supports
 * various operations such as filtering,
 * mapping, sorting, and aggregation.
 *
 * Stream API helps write cleaner, shorter,
 * and more readable code.
 *
 * 2. Real-world Example
 *
 * Consider an Employee Database.
 *
 * Requirement:
 *
 * - Find employees with salary > 50000
 * - Sort them
 * - Display results
 *
 * Before Java 8:
 * Multiple loops and conditions.
 *
 * Java 8:
 * Stream pipeline performs everything elegantly.
 *
 * 3. Important Notes
 *
 * - Introduced in Java 8.
 * - Works on Collections.
 * - Does not modify original collection.
 * - Supports functional programming.
 * - Supports parallel processing.
 *
 * Stream Creation:
 *
 * collection.stream()
 *
 * Arrays.stream()
 *
 * Stream.of()
 *
 * Stream Pipeline:
 *
 * Source
 *   ↓
 * Intermediate Operations
 *   ↓
 * Terminal Operation
 *
 * 4. Interview Questions
 *
 * Q1: What is Stream API?
 *
 * Answer:
 * A framework for processing collections
 * in a functional style.
 *
 * Q2: Is Stream a data structure?
 *
 * Answer:
 * No.
 *
 * It processes data from a source.
 *
 * Q3: Can Stream modify original collection?
 *
 * Answer:
 * No.
 *
 * Streams are non-mutating by default.
 *
 * Q4: Can Stream be reused?
 *
 * Answer:
 * No.
 *
 * Once consumed, it cannot be reused.
 *
 * Q5: What are the types of Stream operations?
 *
 * Answer:
 *
 * - Intermediate Operations
 * - Terminal Operations
 *
 * 5. Internal Working
 *
 * Collection
 *      |
 *      v
 * Stream
 *      |
 * filter()
 *      |
 * map()
 *      |
 * collect()
 *
 * Stream operations are evaluated lazily.
 *
 * Processing happens only when a terminal
 * operation is executed.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -------------------------------------
 *
 * List<Integer>
 * [10,20,30,40,50]
 *
 *          |
 *          v
 *
 * Stream Pipeline
 *
 * filter()
 * map()
 * collect()
 *
 * -------------------------------------
 *
 * Original collection remains unchanged.
 *
 * 7. Time Complexity
 *
 * Depends on operations used.
 *
 * Traversal:
 *
 * O(n)
 *
 * Filtering:
 *
 * O(n)
 *
 * Mapping:
 *
 * O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Stream stores data.
 *
 * False.
 *
 * It processes data.
 *
 * Trap 2:
 * Stream modifies original collection.
 *
 * False.
 *
 * Trap 3:
 * Stream can be reused.
 *
 * False.
 *
 * Trap 4:
 * Intermediate operations execute immediately.
 *
 * False.
 *
 * They execute only after terminal operation.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Stream Creation
 * - filter()
 * - map()
 * - forEach()
 *
 * 10. Output
 *
 * Numbers Greater Than 20
 * 60
 * 80
 * 100
 *
 * =========================================================
 */
public class StreamAPIExample {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40, 50);

        System.out.println("Numbers Greater Than 20");

        numbers.stream()
                .filter(number -> number > 20)
                .map(number -> number * 2)
                .forEach(System.out::println);

        System.out.println();

        Stream<String> technologies =
                Stream.of(
                        "Java",
                        "Spring Boot",
                        "Docker"
                );

        technologies.forEach(System.out::println);

        List<Integer> integerList = Arrays.asList(2,4,6,1,34,4,5,13,4,5,42,2,10,8,4,3);
        integerList.stream().
                filter(num->num>10)
                .map(num->num*10)
                .forEach(System.out::println);

        Stream<String> stringStream= Stream.of("veeresh","java","backend","developer");
        stringStream.forEach(System.out::println);
    }
}