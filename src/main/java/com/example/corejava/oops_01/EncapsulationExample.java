package com.example.corejava.oops_01;


import com.example.corejava.oops_01.helper.Employee;

/**
 * =========================================================
 * Topic: Encapsulation
 * =========================================================
 *
 * 1. Definition
 * Encapsulation means wrapping data (variables)
 * and methods into a single unit.
 *
 * Data is hidden using private access modifier.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * ATM Machine
 *
 * User cannot directly access internal bank data.
 * Access happens only through methods.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * 1. Achieved using private variables.
 * 2. Access provided using getters/setters.
 * 3. Provides data security.
 * 4. Improves maintainability.
 * 5. Also known as Data Hiding.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is encapsulation?
 * Answer:
 * Wrapping data and methods together
 * into a single unit.
 *
 * Q2. How to achieve encapsulation?
 * Answer:
 * By making variables private and
 * providing public getter/setter methods.
 *
 * Q3. Advantages of encapsulation?
 * Answer:
 * - Security
 * - Data hiding
 * - Better maintainability
 * - Controlled access
 *
 * Q4. Is encapsulation and data hiding same?
 * Answer:
 * Encapsulation is the mechanism,
 * data hiding is the result.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * Employee class contains:
 * - private variables
 * - public getter/setter methods
 *
 * =========================================================
 *
 * 6. Output
 *
 * Employee Id   : 101
 * Employee Name : Veeresh
 *
 * =========================================================
 */

public class EncapsulationExample {

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.setId(101);
        employee.setName("Veeresh");

        System.out.println("Employee Id   : " + employee.getId());
        System.out.println("Employee Name : " + employee.getName());
    }
}