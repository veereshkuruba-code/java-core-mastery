package com.example.corejava.serialization_10;

import com.example.corejava.serialization_10.helper.EmployeeV1;

import java.io.*;

/**
 * =========================================================
 * Topic: serialVersionUID
 * =========================================================
 *
 * 1. Definition
 * serialVersionUID is a unique version identifier used by
 * JVM during serialization and deserialization to verify
 * that sender and receiver have compatible class versions.
 *
 * 2. Real-world Example
 * Suppose an object is serialized today and stored in a file.
 * After deployment, the class structure changes.
 * During deserialization JVM must verify whether the old
 * serialized object is compatible with the new class.
 *
 * serialVersionUID solves this problem.
 *
 * 3. Important Notes
 * - serialVersionUID is a version control mechanism.
 * - It should be declared explicitly.
 * - JVM generates one automatically if not provided.
 * - Class changes may generate a different UID.
 * - Mismatch causes InvalidClassException.
 *
 * 4. Interview Questions
 *
 * Q1: What is serialVersionUID?
 * A: A unique version identifier for Serializable classes.
 *
 * Q2: Why is it needed?
 * A: To verify compatibility during deserialization.
 *
 * Q3: What happens if UID mismatches?
 * A: InvalidClassException is thrown.
 *
 * Q4: Is serialVersionUID mandatory?
 * A: No, but strongly recommended.
 *
 * Q5: What if we don't define it?
 * A: JVM generates one automatically.
 *
 * 5. Internal Working
 *
 * Serialization:
 *
 * EmployeeV1
 * UID = 1L
 *      |
 *      v
 * employee.ser
 *
 * Deserialization:
 *
 * employee.ser
 *      |
 *      v
 * Current Class UID = 1L
 *      |
 *      v
 * Match -> Success
 *
 * If:
 *
 * File UID = 1L
 * Class UID = 2L
 *
 * JVM throws:
 *
 * InvalidClassException
 *
 * 6. Memory Representation
 *
 * Serialized Data
 * -------------------------
 * Object Data
 * UID = 1L
 * -------------------------
 *
 * JVM compares stored UID with current class UID.
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * n = object graph size
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think serialVersionUID is object ID.
 *
 * Reality:
 * It is class version ID.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think JVM ignores UID.
 *
 * Reality:
 * JVM validates UID before deserialization.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers think UID is mandatory.
 *
 * Reality:
 * JVM can generate it automatically.
 *
 * ---------------------------------------------------------
 *
 * Trap 4:
 * Many developers think adding a field always breaks
 * deserialization.
 *
 * Reality:
 * Explicit serialVersionUID can maintain compatibility.
 *
 * ---------------------------------------------------------
 *
 * Trap 5:
 * Many developers rely on generated UID.
 *
 * Reality:
 * Explicit declaration is recommended in production.
 *
 * 9. Code Example
 * Demonstrates explicit serialVersionUID declaration.
 *
 * 10. Output
 *
 * EmployeeV1(id=101, name=John)
 *
 * =========================================================
 */
public class SerialVersionUIDExample {

    private static final String FILE_NAME =
            "employee-uid.ser";

    public static void main(String[] args) {

        EmployeeV1 employee =
                new EmployeeV1(101, "John");

        serialize(employee);

        EmployeeV1 deserialized =
                deserialize();

        System.out.println(deserialized);
    }

    private static void serialize(EmployeeV1 employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static EmployeeV1 deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeV1) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}