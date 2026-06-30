package com.example.corejava.serialization_10;

import com.example.corejava.serialization_10.helper.EmployeeWithStaticField;

import java.io.*;

/**
 * =========================================================
 * Topic: Static Variable Serialization
 * =========================================================
 *
 * 1. Definition
 * Static variables are not serialized because they belong
 * to the class rather than an object.
 *
 * 2. Real-world Example
 * Configuration values shared across all objects.
 *
 * 3. Important Notes
 * - Serialization saves object state.
 * - Static variables belong to class memory.
 * - Static fields are ignored during serialization.
 * - Current class value is used after deserialization.
 *
 * 4. Interview Questions
 *
 * Q1: Are static variables serialized?
 * A: No.
 *
 * Q2: Why?
 * A: Serialization stores object state only.
 *
 * Q3: Where are static variables stored?
 * A: Class Area / Metaspace.
 *
 * Q4: What value appears after deserialization?
 * A: Current static value from class.
 *
 * 5. Internal Working
 *
 * Employee Object
 * -------------------
 * id=101      ✓
 * name=John   ✓
 * -------------------
 *
 * Employee Class
 * -------------------
 * company=OpenAI ✗
 * -------------------
 *
 * Only object fields are serialized.
 *
 * 6. Memory Representation
 *
 * Heap
 * -------------------
 * Employee Object
 * id=101
 * name=John
 * -------------------
 *
 * Metaspace
 * -------------------
 * companyName=OpenAI
 * -------------------
 *
 * Serialization stores Heap object state only.
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think static fields belong to objects.
 *
 * Reality:
 * Static fields belong to the class.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think static fields are serialized.
 *
 * Reality:
 * JVM ignores static fields.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers expect old static values after
 * deserialization.
 *
 * Reality:
 * Current class value is used.
 *
 * 9. Code Example
 * Demonstrates static field behavior.
 *
 * 10. Output
 *
 * Before Serialization:
 * EmployeeWithStaticField(id=101, name=John)
 * Company=OpenAI
 *
 * After Deserialization:
 * EmployeeWithStaticField(id=101, name=John)
 * Company=Google
 *
 * =========================================================
 */
public class StaticVariableSerializationExample {

    private static final String FILE_NAME =
            "employee-static.ser";

    public static void main(String[] args) {

        EmployeeWithStaticField employee =
                new EmployeeWithStaticField(
                        101,
                        "John"
                );

        System.out.println("Before Serialization:");
        System.out.println(employee);

        System.out.println(
                "Company = "
                        + EmployeeWithStaticField.getCompanyName()
        );

        serialize(employee);

        EmployeeWithStaticField.setCompanyName(
                "Google"
        );

        EmployeeWithStaticField deserialized =
                deserialize();

        System.out.println("\nAfter Deserialization:");
        System.out.println(deserialized);

        System.out.println(
                "Company = "
                        + EmployeeWithStaticField.getCompanyName()
        );
    }

    private static void serialize(
            EmployeeWithStaticField employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static EmployeeWithStaticField deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeWithStaticField)
                    ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}