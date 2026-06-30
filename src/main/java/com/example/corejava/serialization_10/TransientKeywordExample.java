package com.example.corejava.serialization_10;


import com.example.corejava.serialization_10.helper.EmployeeWithPassword;

import java.io.*;

/**
 * =========================================================
 * Topic: transient Keyword
 * =========================================================
 *
 * 1. Definition
 * transient keyword prevents a field from being serialized.
 *
 * 2. Real-world Example
 * - Passwords
 * - OTPs
 * - Security Tokens
 * - Temporary Cache Data
 *
 * 3. Important Notes
 * - transient fields are skipped during serialization.
 * - JVM assigns default values during deserialization.
 * - Works only with instance variables.
 * - Static variables are already not serialized.
 *
 * 4. Interview Questions
 *
 * Q1: What is transient?
 * A: Keyword used to exclude fields from serialization.
 *
 * Q2: Why use transient?
 * A: To avoid storing sensitive or unnecessary data.
 *
 * Q3: What value is assigned after deserialization?
 * A: Default value of datatype.
 *
 * Q4: Does transient work on static fields?
 * A: No need. Static fields are never serialized.
 *
 * 5. Internal Working
 *
 * Serialization Process:
 *
 * Employee
 * ├── id          ✓ Serialized
 * ├── name        ✓ Serialized
 * └── password    ✗ Skipped
 *
 * JVM ignores transient fields while writing object.
 *
 * 6. Memory Representation
 *
 * Before Serialization:
 *
 * Employee
 * -------------------
 * id=101
 * name=John
 * password=admin123
 * -------------------
 *
 * After Deserialization:
 *
 * Employee
 * -------------------
 * id=101
 * name=John
 * password=null
 * -------------------
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think transient encrypts data.
 *
 * Reality:
 * transient only skips serialization.
 * The value still exists in JVM memory and can be accessed
 * while the application is running.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think transient permanently removes data.
 *
 * Reality:
 * The field is skipped only during serialization.
 * The object can still use the field normally before
 * serialization.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers expect the original value after
 * deserialization.
 *
 * Reality:
 * JVM assigns default values.
 *
 * Examples:
 * int      -> 0
 * long     -> 0L
 * double   -> 0.0
 * boolean  -> false
 * Object   -> null
 *
 * ---------------------------------------------------------
 *
 * Trap 4:
 * Many developers think transient works for static fields.
 *
 * Reality:
 * Static fields belong to the class, not the object.
 * Static fields are never serialized, even without transient.
 *
 * ---------------------------------------------------------
 *
 * Trap 5:
 * Many developers think transient provides security.
 *
 * Reality:
 * Use encryption for security.
 * transient only prevents writing the field to the
 * serialized stream.
 *
 * 10. Output
 *
 * Before Serialization:
 * EmployeeWithPassword(id=101, name=John, password=admin123)
 *
 * After Deserialization:
 * EmployeeWithPassword(id=101, name=John, password=null)
 *
 * =========================================================
 */
public class TransientKeywordExample {

    private static final String FILE_NAME =
            "employee-transient.ser";

    public static void main(String[] args) {

        EmployeeWithPassword employee =
                new EmployeeWithPassword(
                        101,
                        "John",
                        "admin123"
                );

        System.out.println("Before Serialization:");
        System.out.println(employee);

        serialize(employee);

        EmployeeWithPassword deserialized =
                deserialize();

        System.out.println("\nAfter Deserialization:");
        System.out.println(deserialized);
        System.out.println("obj= "+employee);
    }

    private static void serialize(
            EmployeeWithPassword employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static EmployeeWithPassword deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeWithPassword)
                    ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}