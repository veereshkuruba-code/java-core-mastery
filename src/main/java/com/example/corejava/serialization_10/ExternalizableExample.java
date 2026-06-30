package com.example.corejava.serialization_10;

import com.example.corejava.serialization_10.helper.EmployeeExternalizable;

import java.io.*;

/**
 * =========================================================
 * Topic: Externalizable Interface
 * =========================================================
 *
 * 1. Definition
 * Externalizable gives complete control over
 * serialization and deserialization process.
 *
 * 2. Real-world Example
 * - High performance systems
 * - Custom binary protocols
 * - Network communication frameworks
 * - Selective field serialization
 *
 * 3. Important Notes
 * - Externalizable extends Serializable.
 * - writeExternal() performs serialization.
 * - readExternal() performs deserialization.
 * - JVM does not serialize fields automatically.
 * - Public no-arg constructor is mandatory.
 *
 * 4. Interview Questions
 *
 * Q1: What is Externalizable?
 * A: Interface that provides complete control over
 * serialization process.
 *
 * Q2: Which methods must be implemented?
 * A: writeExternal() and readExternal().
 *
 * Q3: Is no-arg constructor required?
 * A: Yes.
 *
 * Q4: Does JVM serialize fields automatically?
 * A: No.
 *
 * Q5: Which is more flexible?
 * A: Externalizable.
 *
 * 5. Internal Working
 *
 * Serialization:
 *
 * Employee
 *      |
 * writeExternal()
 *      |
 * File
 *
 * Deserialization:
 *
 * File
 *      |
 * readExternal()
 *      |
 * Employee
 *
 * JVM delegates entire responsibility to developer.
 *
 * 6. Memory Representation
 *
 * Object:
 *
 * id=101
 * name=John
 * password=admin123
 *
 * Stored:
 *
 * id=101
 * name=John
 *
 * password skipped intentionally.
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think Externalizable and
 * Serializable are identical.
 *
 * Reality:
 * Externalizable gives full control.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think JVM serializes fields.
 *
 * Reality:
 * Developer must explicitly write fields.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers forget no-arg constructor.
 *
 * Reality:
 * Deserialization requires public no-arg constructor.
 *
 * ---------------------------------------------------------
 *
 * Trap 4:
 * Many developers think all fields are saved.
 *
 * Reality:
 * Only fields written in writeExternal()
 * are persisted.
 *
 * 9. Code Example
 * Demonstrates custom field selection.
 *
 * 10. Output
 *
 * Public No-Arg Constructor Invoked
 *
 * Before Serialization:
 * EmployeeExternalizable(
 * id=101,
 * name=John,
 * password=admin123
 * )
 *
 * Public No-Arg Constructor Invoked
 *
 * After Deserialization:
 * EmployeeExternalizable(
 * id=101,
 * name=John,
 * password=null
 * )
 *
 * =========================================================
 */
public class ExternalizableExample {

    private static final String FILE_NAME =
            "externalizable.ser";

    public static void main(String[] args) {

        EmployeeExternalizable employee =
                new EmployeeExternalizable(
                        101,
                        "John",
                        "admin123"
                );

        System.out.println(
                "Before Serialization:"
        );

        System.out.println(employee);

        serialize(employee);

        EmployeeExternalizable deserialized =
                deserialize();

        System.out.println(
                "\nAfter Deserialization:"
        );

        System.out.println(deserialized);
    }

    private static void serialize(
            EmployeeExternalizable employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static EmployeeExternalizable deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeExternalizable)
                    ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}