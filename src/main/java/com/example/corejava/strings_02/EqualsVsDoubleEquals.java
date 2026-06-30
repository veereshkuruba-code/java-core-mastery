package com.example.corejava.strings_02;

/**
 * =========================================================
 * Topic: == vs equals()
 * =========================================================
 *
 * 1. Definition
 *
 * == operator:
 * Compares references (memory addresses).
 *
 * equals() method:
 * Compares actual content/data.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * ==
 * Checks whether two house keys
 * point to same house.
 *
 * equals()
 * Checks whether two houses
 * look identical internally.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * == :
 * 1. Reference comparison
 * 2. Checks memory location
 * 3. Used for primitives and references
 *
 * equals() :
 * 1. Content comparison
 * 2. Defined in Object class
 * 3. Overridden in String class
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between == and equals()?
 *
 * == :
 * - Reference comparison
 * - Memory address check
 *
 * equals() :
 * - Content comparison
 * - Value/data check
 *
 * Q2. Why s1 == s2 becomes true
 * for String literals?
 * Answer:
 * Due to String Constant Pool reuse.
 *
 * Q3. Why equals() returns true
 * for different objects?
 * Answer:
 * Because contents are same.
 *
 * Q4. Can == compare content?
 * Answer:
 * No.
 *
 * Q5. Which is overridden in String class?
 * Answer:
 * equals()
 *
 * =========================================================
 *
 * 5. Internal Working
 *
 * == :
 * Compares object references.
 *
 * equals() :
 * String class overrides equals()
 * to compare character sequences.
 *
 * =========================================================
 *
 * 6. Memory Representation
 *
 * String s1 = "Java";
 * String s2 = "Java";
 *
 * SCP:
 * ----------------
 * "Java" <--- s1
 *          <--- s2
 *
 * s1 == s2 -> true
 *
 * ---------------------------------------------------------
 *
 * String s3 = new String("Java");
 *
 * Heap:
 * ----------------
 * Object("Java") <--- s3
 *
 * s1 == s3 -> false
 * s1.equals(s3) -> true
 *
 * =========================================================
 *
 * 7. Time Complexity
 *
 * == :
 * O(1)
 *
 * equals() :
 * O(n)
 * because characters are compared.
 *
 * =========================================================
 *
 * 8. Code Example
 *
 * Demonstrates:
 * - reference comparison
 * - content comparison
 * - SCP behavior
 *
 * =========================================================
 *
 * 9. Output
 *
 * s1 == s2 : true
 *
 * s1 == s3 : false
 *
 * s1.equals(s3) : true
 *
 * =========================================================
 */

public class EqualsVsDoubleEquals {

    public static void main(String[] args) {

        // SCP Objects
        String s1 = "Java";
        String s2 = "Java";

        // Heap Object
        String s3 = new String("Java");

        System.out.println(
                "s1 == s2 : " + (s1 == s2)
        );

        System.out.println();

        System.out.println(
                "s1 == s3 : " + (s1 == s3)
        );

        System.out.println();

        System.out.println(
                "s1.equals(s3) : "
                        + s1.equals(s3)
        );
    }
}