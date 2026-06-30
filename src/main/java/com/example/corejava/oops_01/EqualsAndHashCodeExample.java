package com.example.corejava.oops_01;

import com.example.corejava.oops_01.helper.EmployeeEquals;

/**
 * =========================================================
 * Topic: equals() and hashCode()
 * =========================================================
 *
 * 1. Definition
 *
 * equals():
 * Used to compare object contents.
 *
 * hashCode():
 * Returns integer hash value of object.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Employee records comparison.
 *
 * Two employees having same id and name
 * should be considered equal.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. equals() compares object data.
 * 2. hashCode() used in hashing collections.
 *
 * Collections:
 * - HashMap
 * - HashSet
 * - Hashtable
 *
 * 3. If equals() is overridden,
 *    hashCode() must also be overridden.
 *
 * 4. Equal objects must have same hashCode.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Purpose of equals() method?
 * Answer:
 * Used to compare object contents.
 *
 * Q2. Purpose of hashCode() method?
 * Answer:
 * Generates hash value for object.
 *
 * Q3. Why override hashCode()
 * when equals() is overridden?
 * Answer:
 * To maintain contract between
 * equals() and hashCode().
 *
 * Q4. What happens if only equals()
 * is overridden?
 * Answer:
 * Hash-based collections may behave incorrectly.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * EmployeeEquals class overrides:
 * - equals()
 * - hashCode()
 *
 * =========================================================
 *
 * 6. Output
 *
 * emp1 equals emp2 : true
 * emp1 hashCode    : same value
 * emp2 hashCode    : same value
 *
 * =========================================================
 */

public class EqualsAndHashCodeExample {

    public static void main(String[] args) {

        EmployeeEquals emp1 =
                new EmployeeEquals(101, "Veeresh");

        EmployeeEquals emp2 =
                new EmployeeEquals(101, "Veeresh");

        System.out.println(
                "emp1 equals emp2 : " + emp1.equals(emp2)
        );

        System.out.println(
                "emp1 hashCode    : " + emp1.hashCode()
        );

        System.out.println(
                "emp2 hashCode    : " + emp2.hashCode()
        );
    }
}