package com.example.corejava.collections_03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * =========================================================
 * Topic: Comparable vs Comparator
 * =========================================================
 *
 * 1. Definition
 *
 * Comparable:
 * Used for natural/default sorting.
 *
 * Comparator:
 * Used for custom sorting.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Employee Sorting
 *
 * Comparable:
 * Sort employees by id.
 *
 * Comparator:
 * Sort employees by:
 * - name
 * - salary
 * - age
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * Comparable:
 *
 * 1. Present in java.lang package.
 *
 * 2. Contains:
 *
 * compareTo()
 *
 * 3. Natural sorting.
 *
 * 4. Class itself modified.
 *
 * ---------------------------------------------------------
 *
 * Comparator:
 *
 * 1. Present in java.util package.
 *
 * 2. Contains:
 *
 * compare()
 *
 * 3. Custom sorting.
 *
 * 4. Class modification not required.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between Comparable
 * and Comparator?
 *
 * Comparable:
 * - compareTo()
 * - Natural sorting
 * - Single sorting logic
 *
 * Comparator:
 * - compare()
 * - Custom sorting
 * - Multiple sorting logics
 *
 * Q2. Which package contains Comparable?
 * Answer:
 * java.lang
 *
 * Q3. Which package contains Comparator?
 * Answer:
 * java.util
 *
 * Q4. Can we create multiple Comparators?
 * Answer:
 * Yes.
 *
 * Q5. Which is used by TreeSet/TreeMap
 * for custom sorting?
 * Answer:
 * Comparator.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Comparable:
 *
 * Collections.sort()
 *
 * internally calls:
 *
 * compareTo()
 *
 * ---------------------------------------------------------
 *
 * Comparator:
 *
 * Collections.sort(list, comparator)
 *
 * internally calls:
 *
 * compare()
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * Comparable:
 *
 * Employee
 *    |
 * compareTo()
 *
 * ---------------------------------------------------------
 *
 * Comparator:
 *
 * Employee
 *
 * NameComparator
 * SalaryComparator
 * AgeComparator
 *
 * Multiple sorting strategies.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * Collections.sort()
 *
 * O(n log n)
 *
 * =========================================================
 *
 * 8. Interview Traps
 *
 * Q1. Can class have multiple
 * Comparable implementations?
 *
 * Answer:
 * No.
 *
 * Q2. Can class have multiple
 * Comparator implementations?
 *
 * Answer:
 * Yes.
 *
 * Q3. Which is preferred for
 * custom sorting?
 *
 * Answer:
 * Comparator.
 *
 * Q4. Which one modifies domain class?
 *
 * Answer:
 * Comparable.
 *
 * =========================================================
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - Comparable sorting by id
 * - Comparator sorting by name
 *
 * =========================================================
 *
 * 10. Output
 *
 * Comparable (Id Sorting):
 * [Employee{id=1,name='Rahul'},
 *  Employee{id=2,name='Aman'},
 *  Employee{id=3,name='Veeresh'}]
 *
 * Comparator (Name Sorting):
 * [Employee{id=2,name='Aman'},
 *  Employee{id=1,name='Rahul'},
 *  Employee{id=3,name='Veeresh'}]
 *
 * =========================================================
 */

public class ComparableVsComparator {

    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>();

        employees.add(
                new Employee(3, "Veeresh")
        );

        employees.add(
                new Employee(1, "Rahul")
        );

        employees.add(
                new Employee(2, "Aman")
        );

        // Comparable
        Collections.sort(employees);

        System.out.println(
                "Comparable (Id Sorting)"
        );

        employees.forEach(
                System.out::println
        );

        System.out.println();

        // Comparator
        employees.sort(
                Comparator.comparing(
                        Employee::getName
                )
        );

        System.out.println(
                "Comparator (Name Sorting)"
        );

        employees.forEach(
                System.out::println
        );

        List<Employee> employeesduplicate =
                new ArrayList<>();

        employeesduplicate.add(
                new Employee(108, "Veeresh")
        );employeesduplicate.add(
                new Employee(101, "Kang")
        );employeesduplicate.add(
                new Employee(105, "thanos")
        );

        Collections.sort(employeesduplicate);
        System.out.println("by id default"+employeesduplicate);


        employeesduplicate.sort(Comparator.comparing(Employee::getName));

        System.out.println("by name default"+employeesduplicate);

    }
}

/**
 * Comparable Example
 */
class Employee implements Comparable<Employee> {

    private int id;
    private String name;

    public Employee(
            int id,
            String name
    ) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(
            Employee other
    ) {

        return Integer.compare(
                this.id,
                other.id
        );
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {

        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}