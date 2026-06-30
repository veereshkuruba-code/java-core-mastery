package com.example.corejava.collections_03;

import java.util.Set;
import java.util.TreeSet;

/**
 * =========================================================
 * Topic: TreeSet
 * =========================================================
 *
 * 1. Definition
 *
 * TreeSet is a Set implementation
 * that stores unique elements in
 * sorted order.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Leaderboard Rankings
 *
 * Scores should be:
 * - unique
 * - automatically sorted
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Does NOT allow duplicates.
 *
 * 2. Stores elements in sorted order.
 *
 * 3. Does NOT maintain insertion order.
 *
 * 4. Does NOT allow null.
 *
 * 5. Not thread-safe.
 *
 * 6. Internally uses TreeMap.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Which data structure used internally
 * by TreeSet?
 * Answer:
 * TreeMap (Red-Black Tree).
 *
 * Q2. Does TreeSet allow duplicates?
 * Answer:
 * No.
 *
 * Q3. Does TreeSet maintain insertion order?
 * Answer:
 * No.
 *
 * Q4. How does TreeSet sort data?
 * Answer:
 * Natural Ordering or Comparator.
 *
 * Q5. Does TreeSet allow null?
 * Answer:
 * No.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * TreeSet internally uses:
 *
 * TreeMap
 *
 * ---------------------------------------------------------
 *
 * TreeMap internally uses:
 *
 * Red-Black Tree
 *
 * ---------------------------------------------------------
 *
 * Every element stored as:
 *
 * element -> PRESENT
 *
 * Similar to HashSet:
 *
 * element stored as key.
 *
 * Dummy object stored as value.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Example:
 *
 * Inserted:
 *
 * 50
 * 10
 * 30
 * 70
 * 20
 *
 * Stored:
 *
 *         30
 *        /  \
 *      10    50
 *        \     \
 *        20     70
 *
 * Sorted Output:
 *
 * 10 20 30 50 70
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * add()         -> O(log n)
 * remove()      -> O(log n)
 * contains()    -> O(log n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Difference between
 * HashSet and TreeSet?
 *
 * HashSet:
 * - O(1)
 * - Unordered
 *
 * TreeSet:
 * - O(log n)
 * - Sorted
 *
 * Q2. Why TreeSet slower than HashSet?
 * Answer:
 * Tree traversal required.
 *
 * Q3. Can TreeSet store custom objects?
 * Answer:
 * Yes.
 *
 * Using:
 * - Comparable
 * - Comparator
 *
 * Q4. Why null not allowed?
 * Answer:
 * TreeSet compares elements
 * for sorting.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - automatic sorting
 * - duplicate prevention
 * - unique elements
 *
 * =========================================================
 *
 * 10. Output
 *
 * TreeSet :
 * [10, 20, 30, 50, 70]
 *
 * Size :
 * 5
 *
 * =========================================================
 */

public class TreeSetExample {

    public static void main(String[] args) {

        Set<Integer> numbers =
                new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(70);
        numbers.add(20);

        // Duplicate
        numbers.add(30);

        System.out.println(
                "TreeSet : "
                        + numbers
        );

        System.out.println();

        System.out.println(
                "Size : "
                        + numbers.size()
        );
    }
}