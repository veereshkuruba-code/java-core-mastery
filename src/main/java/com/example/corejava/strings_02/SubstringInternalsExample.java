package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: Substring Internals
 * =========================================================
 *
 * 1. Definition
 *
 * substring() method is used to extract
 * part of a string.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * Extracting:
 *
 * "2025-08-15"
 *
 * into:
 * - year
 * - month
 * - date
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. substring() returns new String.
 *
 * 2. Original String remains unchanged.
 *
 * 3. Two versions available:
 *
 * substring(beginIndex)
 *
 * substring(beginIndex, endIndex)
 *
 * 4. beginIndex inclusive.
 *
 * 5. endIndex exclusive.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What does substring() do?
 * Answer:
 * Extracts part of string.
 *
 * Q2. Is beginIndex inclusive?
 * Answer:
 * Yes.
 *
 * Q3. Is endIndex inclusive?
 * Answer:
 * No.
 *
 * Q4. Does substring()
 * modify original String?
 * Answer:
 * No.
 *
 * Q5. What happens if invalid index used?
 * Answer:
 * StringIndexOutOfBoundsException occurs.
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * Java 6:
 * substring() shared original char array.
 *
 * Problem:
 * Large original strings remained in memory.
 *
 * ---------------------------------------------------------
 *
 * Java 7+:
 * substring() creates new character array.
 *
 * Better memory management.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String str = "Java Programming";
 *
 * substring(0,4)
 *
 * Creates:
 * "Java"
 *
 * Original String remains unchanged.
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * substring():
 * O(n)
 *
 * where n = substring length
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - substring extraction
 * - beginIndex
 * - endIndex
 *
 * =========================================================
 *
 * 9. Output
 *
 * Original String : Java Programming
 *
 * substring(0,4)  : Java
 *
 * substring(5)    : Programming
 *
 * =========================================================
 */

public class SubstringInternalsExample {

    public static void main(String[] args) {

        String str = "Java Programming";

        System.out.println(
                "Original String : " + str
        );

        System.out.println();

        // beginIndex inclusive
        // endIndex exclusive
        String substring1 =
                str.substring(0, 4);

        System.out.println(
                "substring(0,4)  : "
                        + substring1
        );

        System.out.println();

        // From index 5 to end
        String substring2 =
                str.substring(5);

        System.out.println(
                "substring(5)    : "
                        + substring2
        );
    }
}