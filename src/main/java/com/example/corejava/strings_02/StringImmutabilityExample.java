package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Immutability
 * =========================================================
 *
 * 1. Definition
 *
 * String objects are immutable in Java.
 *
 * Immutable means:
 * Object state cannot be changed
 * after creation.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Printed passport.
 *
 * Once printed, details cannot be modified.
 * New passport must be created.
 *
 * Similarly String creates new object
 * instead of modifying existing object.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. String class is final.
 *
 * 2. String objects cannot be modified.
 *
 * 3. Any modification creates new object.
 *
 * 4. Immutable objects are thread-safe.
 *
 * 5. String immutability improves:
 * - Security
 * - Performance
 * - Caching
 * - Synchronization
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is immutable object?
 * Answer:
 * Object whose state cannot change.
 *
 * Q2. Is String immutable?
 * Answer:
 * Yes.
 *
 * Q3. Why String is immutable?
 * Answer:
 * - Security
 * - Thread safety
 * - SCP optimization
 * - HashMap key reliability
 *
 * Q4. What happens when String modified?
 * Answer:
 * New object gets created.
 *
 * Q5. Why String used as HashMap key?
 * Answer:
 * Because immutable objects provide
 * consistent hashCode.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * String modification operations:
 * - concat()
 * - +
 * - replace()
 *
 * do NOT modify existing object.
 *
 * Instead:
 * - new String object created
 * - reference updated
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String s1 = "Java";
 *
 * SCP:
 * ----------------
 * "Java" <--- s1
 *
 * ---------------------------------------------------------
 *
 * s1 = s1 + " Programming";
 *
 * SCP:
 * ----------------
 * "Java"
 * "Java Programming" <--- s1
 *
 * Old object remains unchanged.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * String concatenation using + :
 * O(n)
 *
 * Multiple concatenations:
 * inefficient due to new object creation.
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - immutable behavior
 * - new object creation
 * - reference reassignment
 *
 * =========================================================
 *
 * 9. Output
 *
 * Original String : Java
 *
 * Modified String : Java Programming
 *
 * =========================================================
 */

public class StringImmutabilityExample {

    public static void main(String[] args) {

        String str = "Java";

        System.out.println(
                "Original String : " + str
        );

        System.out.println();

        // Creates NEW object
        str = str + " Programming";

        System.out.println(
                "Modified String : " + str
        );
    }
}