package com.example.corejava.serialization_10;

import com.example.corejava.serialization_10.helper.EmployeeWithPassword;
import com.example.corejava.serialization_10.helper.EmployeeWithPasswordNew;

import java.io.*;

/**
 * =========================================================
 * Topic: Custom Serialization
 * =========================================================
 *
 * 1. Definition
 * Custom Serialization allows developers to control
 * how objects are serialized and deserialized.
 *
 * 2. Real-world Example
 * - Password encryption
 * - Sensitive data masking
 * - Data transformation
 * - Backward compatibility handling
 *
 * 3. Important Notes
 * - writeObject() customizes serialization.
 * - readObject() customizes deserialization.
 * - JVM invokes these methods automatically.
 * - Methods must have exact signatures.
 *
 * 4. Interview Questions
 *
 * Q1: Why use custom serialization?
 * A: To customize serialization logic.
 *
 * Q2: Which methods are used?
 * A: writeObject() and readObject().
 *
 * Q3: Who calls these methods?
 * A: JVM during serialization/deserialization.
 *
 * Q4: Are method names mandatory?
 * A: Yes. Exact signatures required.
 *
 * 5. Internal Working
 *
 * Serialization:
 *
 * Employee
 *     |
 * writeObject()
 *     |
 * Encrypt Password
 *     |
 * File
 *
 * Deserialization:
 *
 * File
 *     |
 * readObject()
 *     |
 * Decrypt Password
 *     |
 * Employee
 *
 * 6. Memory Representation
 *
 * Before Serialization:
 *
 * id=101
 * name=John
 * password=admin123
 *
 * Stored File:
 *
 * id=101
 * name=John
 * password=321nimda
 *
 * After Deserialization:
 *
 * id=101
 * name=John
 * password=admin123
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think writeObject() must be public.
 *
 * Reality:
 * JVM expects private methods.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think JVM will call any method name.
 *
 * Reality:
 * Exact method signatures are required.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers think custom serialization replaces
 * default serialization completely.
 *
 * Reality:
 * defaultWriteObject() can still be used.
 *
 * ---------------------------------------------------------
 *
 * Trap 4:
 * Many developers think encryption happens automatically.
 *
 * Reality:
 * Developer must implement logic.
 *
 * 9. Code Example
 * Demonstrates password encryption and decryption.
 *
 * 10. Output
 *
 * Before Serialization:
 * EmployeeWithPassword(
 * id=101,
 * name=John,
 * password=admin123
 * )
 *
 * After Deserialization:
 * EmployeeWithPassword(
 * id=101,
 * name=John,
 * password=admin123
 * )
 *
 * =========================================================
 */
public class CustomSerializationExample {

    private static final String FILE_NAME =
            "custom-serialization.ser";

    public static void main(String[] args) {

        EmployeeWithPasswordNew employee =
                new EmployeeWithPasswordNew(
                        101,
                        "John",
                        "admin123"
                );

        System.out.println(
                "Before Serialization:"
        );
        System.out.println(employee);

        serialize(employee);

        EmployeeWithPasswordNew deserialized =
                deserialize();

        System.out.println(
                "\nAfter Deserialization:"
        );
        System.out.println(deserialized);
    }

    private static void serialize(
            EmployeeWithPasswordNew employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static EmployeeWithPasswordNew deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeWithPasswordNew)
                    ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}