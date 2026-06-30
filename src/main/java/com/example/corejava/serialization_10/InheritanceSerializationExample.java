package com.example.corejava.serialization_10;

import com.example.corejava.serialization_10.helper.EmployeeNew;

import java.io.*;

/**
 * =========================================================
 * Topic: Inheritance and Serialization
 * =========================================================
 *
 * 1. Definition
 * A child class can be serialized even when the parent
 * class does not implement Serializable.
 *
 * 2. Real-world Example
 * Legacy parent classes often do not implement
 * Serializable while newer child classes do.
 *
 * 3. Important Notes
 * - Child can implement Serializable independently.
 * - Parent state is not serialized.
 * - Parent no-arg constructor executes during
 *   deserialization.
 * - Parent fields are restored through constructor.
 *
 * 4. Interview Questions
 *
 * Q1: Can child be Serializable if parent is not?
 * A: Yes.
 *
 * Q2: What happens to parent fields?
 * A: They are not serialized.
 *
 * Q3: How are parent fields restored?
 * A: Parent no-arg constructor executes.
 *
 * Q4: Is no-arg constructor required?
 * A: Yes, for non-serializable parent.
 *
 * 5. Internal Working
 *
 * Serialization:
 *
 * Employee
 * -----------------------
 * id=101      ✔
 * name=John   ✔
 * country     ✘
 * -----------------------
 *
 * Deserialization:
 *
 * Parent Constructor
 *          |
 *          v
 * Parent State Restored
 *          |
 *          v
 * Child State Loaded
 *
 * 6. Memory Representation
 *
 * Employee Object
 * -----------------------
 * id=101
 * name=John
 * country=India
 * -----------------------
 *
 * Serialized Data:
 *
 * id=101
 * name=John
 *
 * country not stored.
 *
 * 7. Time Complexity
 *
 * Serialization   : O(n)
 * Deserialization : O(n)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Many developers think parent must implement
 * Serializable.
 *
 * Reality:
 * Only child needs to implement Serializable.
 *
 * ---------------------------------------------------------
 *
 * Trap 2:
 * Many developers think parent fields are serialized.
 *
 * Reality:
 * Parent fields are skipped.
 *
 * ---------------------------------------------------------
 *
 * Trap 3:
 * Many developers think constructors never execute
 * during deserialization.
 *
 * Reality:
 * Non-serializable parent's constructor executes.
 *
 * ---------------------------------------------------------
 *
 * Trap 4:
 * Many developers think no-arg constructor is optional.
 *
 * Reality:
 * Parent must have accessible no-arg constructor.
 *
 * 9. Code Example
 * Demonstrates parent non-serializable behavior.
 *
 * 10. Output
 *
 * Parent Constructor Invoked
 *
 * Before Serialization:
 * Employee(id=101, name=John, country=India)
 *
 * Parent Constructor Invoked
 *
 * After Deserialization:
 * Employee(id=101, name=John, country=India)
 *
 * =========================================================
 */
public class InheritanceSerializationExample {

    private static final String FILE_NAME =
            "inheritance.ser";

    public static void main(String[] args) {

        EmployeeNew employee =
                new EmployeeNew(
                        101,
                        "John"
                );

        System.out.println(
                "\nBefore Serialization:"
        );
        System.out.println(employee);

        serialize(employee);

        EmployeeNew deserialized =
                deserialize();

        System.out.println(
                "\nAfter Deserialization:"
        );
        System.out.println(deserialized);
    }

    private static void serialize(EmployeeNew employee) {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            oos.writeObject(employee);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static EmployeeNew deserialize() {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (EmployeeNew) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}