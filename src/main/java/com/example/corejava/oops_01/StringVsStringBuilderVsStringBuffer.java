package com.example.corejava.oops_01;

/**
 * =========================================================
 * Topic: String vs StringBuilder vs StringBuffer
 * =========================================================
 *
 * 1. Definition
 *
 * String:
 * Immutable sequence of characters.
 *
 * StringBuilder:
 * Mutable sequence of characters.
 *
 * StringBuffer:
 * Mutable and thread-safe sequence of characters.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * String:
 * Fixed text like user name.
 *
 * StringBuilder:
 * Fast string modifications while building data.
 *
 * StringBuffer:
 * Multi-threaded applications requiring safety.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * String:
 * 1. Immutable
 * 2. Slow for repeated modifications
 * 3. Thread-safe because immutable
 *
 * StringBuilder:
 * 1. Mutable
 * 2. Faster than StringBuffer
 * 3. Not thread-safe
 *
 * StringBuffer:
 * 1. Mutable
 * 2. Thread-safe
 * 3. Slower due to synchronization
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. Difference between String and StringBuilder?
 * Answer:
 *
 * String:
 * - Immutable
 * - Slow for modifications
 *
 * StringBuilder:
 * - Mutable
 * - Faster
 *
 * Q2. Difference between StringBuilder
 * and StringBuffer?
 * Answer:
 *
 * StringBuilder:
 * - Not thread-safe
 * - Faster
 *
 * StringBuffer:
 * - Thread-safe
 * - Slower
 *
 * Q3. Which is fastest?
 * Answer:
 * StringBuilder
 *
 * Q4. Which is thread-safe?
 * Answer:
 * StringBuffer
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Demonstrates:
 * - String immutability
 * - StringBuilder mutability
 * - StringBuffer mutability
 *
 * =========================================================
 *
 * 6. Output
 *
 * Original String : Java
 * Modified String : Java Programming
 *
 * StringBuilder   : Java Programming
 *
 * StringBuffer    : Java Programming
 *
 * =========================================================
 */

public class StringVsStringBuilderVsStringBuffer {

    public static void main(String[] args) {

        // String Example
        String str = "Java";

        str = str + " Programming";

        System.out.println("Modified String : " + str);

        String str1="veeresh";
        System.out.println("before: "+str1);

        String str2=str1.concat("veena");
        System.out.println("aa "+str1);
        System.out.println("after :"+str2);

        System.out.println();

        // StringBuilder Example
        StringBuilder stringBuilder =
                new StringBuilder("Java");

        stringBuilder.append(" Programming");

        System.out.println(
                "StringBuilder   : " + stringBuilder
        );

        StringBuilder builder= new StringBuilder("veeresh");
        builder.append("veena");

        System.out.println("123-->"+builder);

        System.out.println();

        // StringBuffer Example
        StringBuffer stringBuffer =
                new StringBuffer("Java");

        stringBuffer.append(" Programming");

        System.out.println(
                "StringBuffer    : " + stringBuffer
        );


        StringBuffer buffer = new StringBuffer("veeresh");
        buffer.append("veena");
        System.out.println("1223"+buffer);
    }
}