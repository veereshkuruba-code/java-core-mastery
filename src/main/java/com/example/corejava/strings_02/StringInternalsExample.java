package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: String Internals
 * =========================================================
 *
 * 1. Definition
 *
 * String internally stores sequence
 * of characters.
 *
 * In Java, String is implemented as
 * immutable object.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Fixed printed document.
 *
 * Once created, content cannot be modified.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. String class is final.
 *
 * 2. String objects are immutable.
 *
 * 3. Internally String stores:
 *    character array
 *
 * 4. String literals stored in SCP.
 *
 * 5. String methods create new objects.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Is String class final?
 * Answer:
 * Yes.
 *
 * Q2. Why String class final?
 * Answer:
 * To maintain immutability and security.
 *
 * Q3. How String stores data internally?
 * Answer:
 * Using character array.
 *
 * Q4. Why String immutable?
 * Answer:
 * - Security
 * - Thread safety
 * - SCP optimization
 * - HashMap reliability
 *
 * Q5. Does concat() modify original String?
 * Answer:
 * No. New object created.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Java 8:
 * String internally used:
 *
 * private final char[] value;
 *
 * ---------------------------------------------------------
 *
 * String methods:
 * - concat()
 * - replace()
 * - substring()
 *
 * create NEW objects.
 *
 * Original object remains unchanged.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String str = "Java";
 *
 * SCP:
 * ----------------
 * "Java" <--- str
 *
 * ---------------------------------------------------------
 *
 * str.concat(" Programming");
 *
 * New object created:
 *
 * "Java Programming"
 *
 * Original object:
 * "Java"
 *
 * remains unchanged.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * charAt()      -> O(1)
 * equals()      -> O(n)
 * concat()      -> O(n)
 * substring()   -> O(n)
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - immutability
 * - new object creation
 * - concat() behavior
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

public class StringInternalsExample {

    public static void main(String[] args) {

        String str = "Java";

        System.out.println(
                "Original String : " + str
        );

        System.out.println();

        // Creates NEW object
        String modified =
                str.concat(" Programming");

        System.out.println(
                "Modified String : " + modified
        );
    }
}