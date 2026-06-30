package com.example.corejava.java8_05;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * =========================================================
 * Topic: Stream Terminal Operations Example
 * =========================================================
 *
 * 1. Definition
 *
 * Terminal Operations are operations that produce
 * a final result and terminate the Stream pipeline.
 *
 * After a terminal operation is executed,
 * the Stream cannot be reused.
 *
 * 2. Real-world Example
 *
 * Employee Database
 *
 * Filter Employees
 * Sort Employees
 * Count Employees
 *
 * count() is a terminal operation because
 * it produces the final result.
 *
 * 3. Important Notes
 *
 * Terminal Operations:
 *
 * forEach()
 * collect()
 * count()
 * findFirst()
 * findAny()
 * anyMatch()
 * allMatch()
 * noneMatch()
 * reduce()
 * min()
 * max()
 *
 * Characteristics:
 *
 * - Produces final result
 * - Triggers Stream execution
 * - Ends Stream pipeline
 *
 * 4. Interview Questions
 *
 * Q1: What are Terminal Operations?
 *
 * Answer:
 * Operations that produce final results
 * and terminate the stream.
 *
 * Q2: Can a Stream be reused after
 * terminal operation?
 *
 * Answer:
 * No.
 *
 * Q3: Difference between Intermediate
 * and Terminal Operations?
 *
 * Answer:
 *
 * Intermediate:
 * - Returns Stream
 * - Lazy
 *
 * Terminal:
 * - Produces Result
 * - Executes Pipeline
 *
 * Q4: What does reduce() do?
 *
 * Answer:
 * Combines stream elements into a single result.
 *
 * Q5: Which operation triggers execution?
 *
 * Answer:
 * Terminal Operation.
 *
 * 5. Internal Working
 *
 * Collection
 *      |
 * filter()
 *      |
 * map()
 *      |
 * count()
 *
 * count() triggers entire pipeline.
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ----------------------------------
 *
 * Collection
 *
 * Stream Pipeline
 *
 * filter()
 * map()
 *
 * count()
 *
 * Final Result
 *
 * ----------------------------------
 *
 * 7. Time Complexity
 *
 * count()        -> O(n)
 * min()          -> O(n)
 * max()          -> O(n)
 * reduce()       -> O(n)
 * findFirst()    -> O(1) to O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * forEach() is Intermediate Operation.
 *
 * False.
 *
 * Trap 2:
 * Stream can be reused after count().
 *
 * False.
 *
 * Trap 3:
 * reduce() returns Stream.
 *
 * False.
 *
 * Trap 4:
 * Terminal operations are lazy.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - count()
 * - findFirst()
 * - anyMatch()
 * - allMatch()
 * - reduce()
 * - min()
 * - max()
 *
 * 10. Output
 *
 * Count = 7
 * First = 10
 * Any > 50 = true
 * All > 0 = true
 * Sum = 582
 * Min = 1
 * Max = 344
 *
 * =========================================================
 */
public class StreamTerminalOperationsExample {

    public static void main(String[] args) {

        List<Integer> integerList = Arrays.asList(
                10, 9, 5, 1, 3, 6, 69,
                55, 4, 344, 100
        );

        long count = integerList.stream()
                .count();

        System.out.println("Count = " + count);

        Optional<Integer> first =
                integerList.stream()
                        .findFirst();

        System.out.println(
                "First = " + first.orElse(0));

        boolean anyMatch =
                integerList.stream()
                        .anyMatch(num -> num > 50);

        System.out.println(
                "Any > 50 = " + anyMatch);

        boolean allMatch =
                integerList.stream()
                        .allMatch(num -> num > 0);

        System.out.println(
                "All > 0 = " + allMatch);

        int sum = integerList.stream()
                .reduce(0, Integer::sum);

        System.out.println("Sum = " + sum);

        Integer min =
                integerList.stream()
                        .min(Integer::compareTo)
                        .orElse(0);

        System.out.println("Min = " + min);

        Integer max =
                integerList.stream()
                        .max(Integer::compareTo)
                        .orElse(0);

        System.out.println("Max = " + max);
        System.out.println("==================================================");
        List<Integer>listInteger = Arrays.asList(2, 4, 6, 8, 12, 26, 36, 46, 56, 76, 22, 1, 3, 5, 7, 9, 11, 13, 31, 15);
        System.out.println("count");
        System.out.println(listInteger.stream().count());
        System.out.println("find first");
        System.out.println(listInteger.stream().findFirst().orElse(0));
        System.out.println("findany" +listInteger.stream().findAny().orElse(0));
        System.out.println("anymatch >1000"+listInteger.stream().anyMatch(num->num>1000));
        System.out.println("anymatch >69"+listInteger.stream().anyMatch(num->num>69));
        System.out.println("allmatch "+listInteger.stream().allMatch(num->num>0));
        System.out.println("reduce = Combines stream elements into a single result.");
        System.out.println(listInteger.stream().reduce(0,Integer::sum));
        System.out.println(listInteger.stream().reduce(1000,Integer::sum));
        System.out.println("min");
        System.out.println(listInteger.stream().min(Integer::compareTo).orElse(0));
        System.out.println("max");
        System.out.println(listInteger.stream().max(Integer::compareTo).orElse(0));

    }
}