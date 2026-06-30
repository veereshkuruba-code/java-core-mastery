package com.example.corejava.collections_03;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * =========================================================
 * Topic: Fail-Fast vs Fail-Safe Iterator
 * =========================================================
 *
 * 1. Definition
 *
 * Fail-Fast:
 * Iterator immediately throws exception
 * if collection is modified during iteration.
 *
 * ---------------------------------------------------------
 *
 * Fail-Safe:
 * Iterator works on collection copy.
 *
 * No exception occurs during iteration.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Fail-Fast:
 * Teacher checking attendance sheet.
 * If someone changes sheet while checking,
 * process stops.
 *
 * ---------------------------------------------------------
 *
 * Fail-Safe:
 * Teacher uses photocopy of attendance sheet.
 * Original can change without affecting process.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Fail-Fast:
 *
 * 1. Throws ConcurrentModificationException.
 *
 * 2. Uses original collection.
 *
 * 3. Common Collections:
 * - ArrayList
 * - HashMap
 * - HashSet
 *
 * ---------------------------------------------------------
 *
 * Fail-Safe:
 *
 * 1. No ConcurrentModificationException.
 *
 * 2. Uses collection snapshot/copy.
 *
 * 3. Example:
 * - CopyOnWriteArrayList
 * - ConcurrentHashMap
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is Fail-Fast Iterator?
 * Answer:
 * Throws exception when collection is
 * modified during iteration.
 *
 * Q2. What exception is thrown?
 * Answer:
 * ConcurrentModificationException.
 *
 * Q3. What is Fail-Safe Iterator?
 * Answer:
 * Iterator works on collection copy.
 *
 * Q4. Is ConcurrentHashMap fail-fast?
 * Answer:
 * No.
 * It is fail-safe.
 *
 * Q5. Is ArrayList fail-fast?
 * Answer:
 * Yes.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Fail-Fast:
 *
 * Collection maintains:
 *
 * modCount
 *
 * Iterator stores:
 *
 * expectedModCount
 *
 * ---------------------------------------------------------
 *
 * If:
 *
 * modCount != expectedModCount
 *
 * Iterator throws:
 *
 * ConcurrentModificationException
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Fail-Fast:
 *
 * Iterator
 *    |
 *    v
 * Original Collection
 *
 * ---------------------------------------------------------
 *
 * Fail-Safe:
 *
 * Iterator
 *    |
 *    v
 * Collection Copy
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Traversal:
 * O(n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Does Fail-Safe mean completely safe?
 * Answer:
 * No.
 *
 * It works on copy/snapshot.
 *
 * Q2. Which is faster?
 *
 * Fail-Fast
 *
 * because no copy creation.
 *
 * Q3. Which collections are fail-fast?
 *
 * - ArrayList
 * - HashMap
 * - HashSet
 *
 * Q4. Which collections are fail-safe?
 *
 * - ConcurrentHashMap
 * - CopyOnWriteArrayList
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Fail-Fast behavior
 * - Fail-Safe behavior
 *
 * =========================================================
 *
 * 10. Output
 *
 * Fail-Fast Exception:
 * ConcurrentModificationException
 *
 * -------------------------
 *
 * CopyOnWriteArrayList:
 * Java
 * Spring
 *
 * Final List:
 * [Java, Spring, Docker]
 *
 * =========================================================
 */

public class FailFastVsFailSafe {

    public static void main(String[] args) {

        System.out.println("Fail-Fast Example");

        try {

            List<String> list =
                    new ArrayList<>();

            list.add("Java");
            list.add("Spring");

            Iterator<String> iterator =
                    list.iterator();

            while (iterator.hasNext()) {

                String value = iterator.next();

                if ("Java".equals(value)) {

                    // Structural modification
                    list.add("Docker");
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Exception : "
                            + e.getClass().getSimpleName()
            );
        }

        System.out.println();
        System.out.println("-------------------------");
        System.out.println();

        System.out.println("Fail-Safe Example");

        CopyOnWriteArrayList<String> copyList =
                new CopyOnWriteArrayList<>();

        copyList.add("Java");
        copyList.add("Spring");

        Iterator<String> iterator =
                copyList.iterator();

        while (iterator.hasNext()) {

            String value = iterator.next();

            System.out.println(value);

            if ("Java".equals(value)) {

                copyList.add("Docker");
            }
        }

        System.out.println();

        System.out.println(
                "Final List : "
                        + copyList
        );


        ConcurrentHashMap<Integer, String> map =
                new ConcurrentHashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Docker");

        Iterator<Map.Entry<Integer, String>> iteratormap =
                map.entrySet().iterator();

        while (iteratormap.hasNext()) {

            Map.Entry<Integer, String> entry =
                    iteratormap.next();

            System.out.println(
                    entry.getKey() +
                            " -> " +
                            entry.getValue()
            );

            if (entry.getKey() == 1) {

                map.put(4, "Kubernetes");
            }
        }

        System.out.println();

        System.out.println(
                "Final Map : " + map
        );


        List<String> strings=  new ArrayList<>();
        strings.add("one");
        strings.add("two");
        strings.add("three");
        strings.add("four");

        Iterator<String> stringiterator1 = strings.iterator();
        try {

            while (stringiterator1.hasNext()) {

                System.out.println(stringiterator1.next());
                if (stringiterator1.next().equalsIgnoreCase("two")) {
                    strings.add("two again");
                }
            }
        } catch (Exception e) {
            System.out.println("exce "+ e.getClass().getSimpleName());

        }

        CopyOnWriteArrayList<String > stringCopyOnWriteArrayList = new CopyOnWriteArrayList<>();
        stringCopyOnWriteArrayList.add("one");
        stringCopyOnWriteArrayList.add("two");
        stringCopyOnWriteArrayList.add("three");

        Iterator<String> stringIterator = stringCopyOnWriteArrayList.iterator();

        while (stringIterator.hasNext()){
            String next = stringIterator.next();
            System.out.println(next);
            if (next.equalsIgnoreCase("two")) {
                stringCopyOnWriteArrayList.add("two again");
            }
        }

        System.out.println("stringCopyOnWriteArrayList: "+stringCopyOnWriteArrayList);
    }
}