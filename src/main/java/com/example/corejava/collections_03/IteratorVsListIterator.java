package com.example.corejava.collections_03;

import java.util.*;

/**
 * =========================================================
 * Topic: Iterator vs ListIterator
 * =========================================================
 *
 * 1. Definition
 *
 * Iterator:
 * Used to traverse collection elements
 * in forward direction.
 *
 * ---------------------------------------------------------
 *
 * ListIterator:
 * Used to traverse List elements
 * in both forward and backward directions.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Iterator:
 * Reading pages of a book only forward.
 *
 * ListIterator:
 * Reading pages forward and backward.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Iterator:
 *
 * 1. Works with all Collections.
 *
 * 2. Forward traversal only.
 *
 * 3. Can remove elements.
 *
 * Methods:
 * - hasNext()
 * - next()
 * - remove()
 *
 * ---------------------------------------------------------
 *
 * ListIterator:
 *
 * 1. Works only with List.
 *
 * 2. Forward and backward traversal.
 *
 * 3. Can add elements.
 *
 * 4. Can update elements.
 *
 * Methods:
 * - hasPrevious()
 * - previous()
 * - add()
 * - set()
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between Iterator
 * and ListIterator?
 *
 * Iterator:
 * - Forward only
 * - All collections
 *
 * ListIterator:
 * - Forward & Backward
 * - Only List
 *
 * Q2. Can Iterator move backward?
 * Answer:
 * No.
 *
 * Q3. Can ListIterator move backward?
 * Answer:
 * Yes.
 *
 * Q4. Can Iterator add element?
 * Answer:
 * No.
 *
 * Q5. Can ListIterator add element?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Iterator maintains cursor position.
 *
 * next():
 * Moves cursor forward.
 *
 * ---------------------------------------------------------
 *
 * ListIterator maintains:
 *
 * - next cursor
 * - previous cursor
 *
 * Supports bi-directional traversal.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * List:
 *
 * [Java, Spring Boot, Docker]
 *
 * Iterator:
 *
 * →
 *
 * ---------------------------------------------------------
 *
 * ListIterator:
 *
 * ← →
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * next()         -> O(1)
 * previous()     -> O(1)
 * remove()       -> O(1)
 * add()          -> O(1)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Which works with Set?
 *
 * Answer:
 * Iterator
 *
 * Q2. Which works only with List?
 *
 * Answer:
 * ListIterator
 *
 * Q3. Which supports backward traversal?
 *
 * Answer:
 * ListIterator
 *
 * Q4. Which supports add() operation?
 *
 * Answer:
 * ListIterator
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Iterator traversal
 * - ListIterator forward traversal
 * - ListIterator backward traversal
 *
 * =========================================================
 *
 * 10. Output
 *
 * Iterator Traversal:
 * Java
 * Spring Boot
 * Docker
 *
 * ListIterator Forward:
 * Java
 * Spring Boot
 * Docker
 *
 * ListIterator Backward:
 * Docker
 * Spring Boot
 * Java
 *
 * =========================================================
 */

public class IteratorVsListIterator {

    public static void main(String[] args) {

        List<String> technologies =
                new ArrayList<>();

        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("Docker");

        System.out.println(
                "Iterator Traversal:"
        );

        var iterator =
                technologies.iterator();

        while (iterator.hasNext()) {

            System.out.println(
                    iterator.next()
            );
        }

        System.out.println();

        System.out.println(
                "ListIterator Forward:"
        );

        ListIterator<String> listIterator =
                technologies.listIterator();

        while (listIterator.hasNext()) {

            System.out.println(
                    listIterator.next()
            );
        }

        System.out.println();

        System.out.println(
                "ListIterator Backward:"
        );

        while (listIterator.hasPrevious()) {

            System.out.println(
                    listIterator.previous()
            );
        }

        List<Integer> integerList= Arrays.asList(3,4,5,64,3,45,3,23,43);

//        Iterator<Integer> iterator1 = integerList.iterator();
//        while (iterator1.hasNext()){
//            System.out.print(iterator1.next());
//        }


        ListIterator<Integer> integerListIterator = integerList.listIterator(integerList.size());
        while (integerListIterator.hasNext()){
            System.out.println(integerListIterator.next());
        }
        System.out.println(
                "ListIterator Backward:"
        );
        while (integerListIterator.hasPrevious()){
            System.out.println(integerListIterator.previous());
        }
    }
}