package com.example.corejava.java8_05;

import java.util.Optional;

/**
 * =========================================================
 * Topic: Optional Example
 * =========================================================
 *
 * 1. Definition
 *
 * Optional is a container object introduced in Java 8.
 *
 * It may contain a value or may be empty.
 *
 * The primary goal of Optional is to reduce
 * NullPointerException (NPE).
 *
 * Before Java 8:
 *
 * String name = null;
 *
 * name.length(); // NullPointerException
 *
 * Java 8:
 *
 * Optional<String> name =
 *      Optional.ofNullable(null);
 *
 * 2. Real-world Example
 *
 * Consider searching a user in database.
 *
 * User may exist.
 * User may not exist.
 *
 * Instead of returning null,
 * return Optional<User>.
 *
 * This forces developers to handle
 * missing values safely.
 *
 * 3. Important Notes
 *
 * - Introduced in Java 8.
 * - Prevents NullPointerException.
 * - Represents presence or absence of value.
 * - Commonly used in Service and Repository layers.
 * - Frequently asked in interviews.
 *
 * Important Factory Methods:
 *
 * Optional.of()
 * Optional.ofNullable()
 * Optional.empty()
 *
 * Important Instance Methods:
 *
 * isPresent()
 * ifPresent()
 * get()
 * orElse()
 * orElseGet()
 * orElseThrow()
 *
 * 4. Interview Questions
 *
 * Q1: What is Optional?
 *
 * Answer:
 * A container object that may or may not
 * contain a value.
 *
 * Q2: Why was Optional introduced?
 *
 * Answer:
 * To reduce NullPointerException.
 *
 * Q3: Difference between of() and ofNullable()?
 *
 * Answer:
 *
 * Optional.of(value)
 *
 * - Value must not be null
 * - Throws NullPointerException
 *
 * Optional.ofNullable(value)
 *
 * - Accepts null
 * - Returns empty Optional
 *
 * Q4: Difference between orElse() and orElseGet()?
 *
 * Answer:
 *
 * orElse()
 * - Value created eagerly
 *
 * orElseGet()
 * - Value created lazily
 *
 * Q5: Is Optional Serializable?
 *
 * Answer:
 * No.
 *
 * Q6: Should Optional be used as Entity field?
 *
 * Answer:
 * No.
 *
 * Use Optional mainly as a return type.
 *
 * 5. Internal Working
 *
 * Optional
 *      |
 *      +---- Value Present
 *      |
 *      +---- Empty
 *
 * Example:
 *
 * Optional.of("Java")
 *
 *      |
 *      v
 *
 * [Java]
 *
 * Optional.empty()
 *
 *      |
 *      v
 *
 * []
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -------------------------------------
 *
 * Optional Object
 *
 * Value = "Java"
 *
 * OR
 *
 * Value = null
 *
 * -------------------------------------
 *
 * 7. Time Complexity
 *
 * of()              -> O(1)
 * isPresent()       -> O(1)
 * get()             -> O(1)
 * orElse()          -> O(1)
 * orElseGet()       -> O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Optional removes all null checks.
 *
 * False.
 *
 * It helps handle nulls safely.
 *
 * Trap 2:
 * Optional.get() is always safe.
 *
 * False.
 *
 * Empty Optional throws exception.
 *
 * Trap 3:
 * Optional.of(null) is valid.
 *
 * False.
 *
 * Throws NullPointerException.
 *
 * Trap 4:
 * Optional should be used everywhere.
 *
 * False.
 *
 * Mainly use as return type.
 *
 * 9. Code Example
 *
 * Demonstrates:
 * - of()
 * - ofNullable()
 * - isPresent()
 * - ifPresent()
 * - orElse()
 * - orElseGet()
 *
 * 10. Output
 *
 * Technology : Java
 *
 * Spring Boot
 *
 * Default Value
 *
 * Generated Default Value
 *
 * =========================================================
 */
public class OptionalExample {

    public static void main(String[] args) {

        Optional<String> technology =
                Optional.of("Java");

        System.out.println(
                "Technology : "
                        + technology.get());

        Optional<String> framework =
                Optional.ofNullable("Spring Boot");

        framework.ifPresent(System.out::println);

        Optional<String> emptyValue =
                Optional.ofNullable(null);

        System.out.println();

        System.out.println(
                emptyValue.orElse("Default Value"));

        System.out.println();

        System.out.println(
                emptyValue.orElseGet(
                        () -> "Generated Default Value"));

        Optional<String> optionalString = Optional.ofNullable(null);
        System.out.println(optionalString.isEmpty());
        System.out.println(optionalString.orElse("or else"));
        System.out.println(optionalString.orElseGet( ()->"or else get "));
    }
}