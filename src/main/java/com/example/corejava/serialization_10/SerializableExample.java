package com.example.corejava.serialization_10;


import com.example.corejava.serialization_10.helper.Employee;

import java.io.*;

/**
 * =========================================================
 * Topic: Serializable Interface
 * =========================================================
 *
 * 1. Definition
 * Serializable is a marker interface used to convert an
 * object's state into a byte stream so that it can be
 * persisted to a file, database, cache, or transferred
 * over a network.
 *
 * 2. Real-world Example
 * - Storing user session in distributed systems
 * - Sending objects through sockets
 * - Caching objects in Redis/Hazelcast
 * - Saving object state to disk
 *
 * 3. Important Notes
 * - Serializable is a marker interface.
 * - Marker interface contains no methods.
 * - JVM checks Serializable before serialization.
 * - If not implemented, NotSerializableException occurs.
 * - Only object state is serialized.
 * - Static variables are not serialized.
 * - Transient variables are skipped.
 *
 * 4. Interview Questions
 *
 * Q1: What is Serializable?
 * A: Marker interface that enables object serialization.
 *
 * Q2: Why is it called marker interface?
 * A: Because it contains no methods and only provides metadata.
 *
 * Q3: What happens if Serializable is not implemented?
 * A: java.io.NotSerializableException is thrown.
 *
 * Q4: Are static variables serialized?
 * A: No.
 *
 * Q5: Are transient variables serialized?
 * A: No.
 *
 * 5. Internal Working
 *
 * Serialization:
 *
 * Employee Object
 *      |
 *      v
 * ObjectOutputStream
 *      |
 *      v
 * Byte Stream
 *      |
 *      v
 * employee.ser
 *
 * Deserialization:
 *
 * employee.ser
 *      |
 *      v
 * ObjectInputStream
 *      |
 *      v
 * Employee Object
 *
 * JVM verifies Serializable before converting object
 * into binary representation.
 *
 * 6. Memory Representation
 *
 * Heap
 * -------------------------
 * Employee Object
 * id=101
 * name=John
 * salary=50000
 * -------------------------
 *
 * Serialization converts above heap state into bytes.
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * where n = object graph size.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Serializable is not used for persistence only.
 *
 * Trap 2:
 * Marker interface has no methods.
 *
 * Trap 3:
 * Object state is serialized, not methods.
 *
 * Trap 4:
 * Serializable itself contains no implementation.
 *
 * 9. Code Example
 * Demonstrates serialization and deserialization.
 *
 * 10. Output
 *
 * Before Serialization:
 * Employee(id=101, name=John, salary=50000.0)
 *
 * After Deserialization:
 * Employee(id=101, name=John, salary=50000.0)
 *
 * =========================================================
 */
public class SerializableExample {

    private static final String FILE_NAME = "employee.ser";

    public static void main(String[] args) {

        Employee employee =
                new Employee(101, "John", 50000);

        System.out.println("Before Serialization:");
        System.out.println(employee);

        serialize(employee);

        Employee deserializedEmployee = deserialize();

        System.out.println("\nAfter Deserialization:");
        System.out.println(deserializedEmployee);
    }

    private static void serialize(Employee employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Employee deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (Employee) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return null;
    }
}