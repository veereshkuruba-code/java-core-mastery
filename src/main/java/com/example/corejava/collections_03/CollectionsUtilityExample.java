package com.example.corejava.collections_03;

import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * =========================================================
 * Topic: Collections Utility Class
 * =========================================================
 *
 * 1. Definition
 *
 * Collections is a utility class
 * that provides useful methods for
 * operating on collections.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Student Marks Processing:
 *
 * - Sort marks
 * - Find maximum mark
 * - Find minimum mark
 * - Reverse list
 * - Shuffle list
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Collections is a utility class.
 *
 * 2. All methods are static.
 *
 * 3. Present in:
 *
 * java.util.Collections
 *
 * 4. Frequently used methods:
 *
 * - sort()
 * - reverse()
 * - shuffle()
 * - max()
 * - min()
 * - binarySearch()
 * - frequency()
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between
 * Collection and Collections?
 *
 * Collection:
 * Interface
 *
 * Collections:
 * Utility class
 *
 * Q2. Which method used for sorting?
 *
 * Answer:
 * Collections.sort()
 *
 * Q3. Which method reverses list?
 *
 * Answer:
 * Collections.reverse()
 *
 * Q4. Which method randomizes elements?
 *
 * Answer:
 * Collections.shuffle()
 *
 * Q5. Which method finds maximum element?
 *
 * Answer:
 * Collections.max()
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Collections.sort()
 *
 * Uses:
 *
 * TimSort
 *
 * ---------------------------------------------------------
 *
 * TimSort:
 *
 * Combination of:
 *
 * - Merge Sort
 * - Insertion Sort
 *
 * Used since Java 7.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Original:
 *
 * [50, 10, 30]
 *
 * Sorted:
 *
 * [10, 30, 50]
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * sort()            -> O(n log n)
 *
 * binarySearch()    -> O(log n)
 *
 * reverse()         -> O(n)
 *
 * shuffle()         -> O(n)
 *
 * max()             -> O(n)
 *
 * min()             -> O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Is Collections an interface?
 *
 * Answer:
 * No.
 *
 * Utility class.
 *
 * Q2. Which sorting algorithm used by
 * Collections.sort()?
 *
 * Answer:
 * TimSort
 *
 * Q3. Does binarySearch()
 * work on unsorted list?
 *
 * Answer:
 * No.
 *
 * List must be sorted.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - sort()
 * - reverse()
 * - shuffle()
 * - max()
 * - min()
 * - binarySearch()
 *
 * =========================================================
 *
 * 10. Output
 *
 * Original :
 * [50, 10, 30, 20, 40]
 *
 * Sorted :
 * [10, 20, 30, 40, 50]
 *
 * Reverse :
 * [50, 40, 30, 20, 10]
 *
 * Max :
 * 50
 *
 * Min :
 * 10
 *
 * =========================================================
 */

public class CollectionsUtilityExample {

    public static void main(String[] args) {

        List<Integer> numbers =
                new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        System.out.println(
                "Original : "
                        + numbers
        );

        System.out.println();

        // sort()
        Collections.sort(numbers);

        System.out.println(
                "Sorted : "
                        + numbers
        );

        System.out.println();

        // reverse()
        Collections.reverse(numbers);

        System.out.println(
                "Reverse : "
                        + numbers
        );

        System.out.println();

        // shuffle()
        Collections.shuffle(numbers);

        System.out.println(
                "Shuffle : "
                        + numbers
        );

        System.out.println();

        // max()
        System.out.println(
                "Max : "
                        + Collections.max(numbers)
        );

        System.out.println();

        // min()
        System.out.println(
                "Min : "
                        + Collections.min(numbers)
        );

        System.out.println();

        // binarySearch()
        Collections.sort(numbers);

        int index =
                Collections.binarySearch(
                        numbers,
                        30
                );

        System.out.println(
                "Index of 30 : "
                        + index
        );

        System.out.println();

        // frequency()
        List<Integer> duplicateNumbers =
                List.of(10, 20, 10, 30, 10);

        System.out.println(
                "Frequency of 10 : "
                        + Collections.frequency(
                        duplicateNumbers,
                        10
                )
        );

        List<Integer> numbersDuplicate =
                new ArrayList<>();

        numbersDuplicate.add(80);
        numbersDuplicate.add(10);
        numbersDuplicate.add(50);
        numbersDuplicate.add(5);
        numbersDuplicate.add(40);

        System.out.println("original "+numbersDuplicate);
        Collections.sort(numbersDuplicate);
        System.out.println("sort "+numbersDuplicate);
        System.out.println("size"+numbersDuplicate.size());
        Collections.reverse(numbersDuplicate);
        System.out.println("reverse "+numbersDuplicate);
        Collections.shuffle(numbersDuplicate);
        System.out.println("shuffle "+numbersDuplicate);

        System.out.println("max "+Collections.max(numbersDuplicate));
        System.out.println("min "+Collections.min(numbersDuplicate));

        System.out.println("binary -->");

        Collections.sort(numbersDuplicate);
        System.out.println(numbersDuplicate);

        int C = Collections.binarySearch(numbersDuplicate, 40);

        System.out.println("indexduplicate"+C);

        List<Integer> duplicates = List.of(10,25,5,51,5,10,25,44,44,10);
        int frequency = Collections.frequency(duplicates, 5);
        System.out.println("freeequency of 5 "+frequency);
    }
}