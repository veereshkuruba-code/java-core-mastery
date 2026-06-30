package com.example.corejava.solid_09;

import com.example.corejava.solid_09.helper.CreditCardPayment;
import com.example.corejava.solid_09.helper.PaymentProcessor;
import com.example.corejava.solid_09.helper.UpiPayment;

/**
 * =========================================================
 * Topic: Open Closed Principle (OCP)
 * =========================================================
 *
 * 1. Definition
 *
 * Software entities should be:
 *
 * Open For Extension
 * Closed For Modification
 *
 * Meaning:
 *
 * We should be able to add new functionality
 * without modifying existing code.
 *
 * 2. Real-world Example
 *
 * Payment System
 *
 * Existing:
 * - UPI
 * - Credit Card
 *
 * Tomorrow:
 * - PayPal
 * - Net Banking
 *
 * We should add new payment methods
 * without changing existing implementation.
 *
 * 3. Important Notes
 *
 * Open:
 *
 * New functionality can be added.
 *
 * Closed:
 *
 * Existing code remains untouched.
 *
 * Benefits:
 *
 * - Less Bugs
 * - Easier Maintenance
 * - Better Extensibility
 *
 * 4. Interview Questions
 *
 * Q1: What is Open Closed Principle?
 *
 * Answer:
 *
 * Open for extension,
 * closed for modification.
 *
 * Q2: Why is OCP important?
 *
 * Answer:
 *
 * Existing tested code remains unchanged.
 *
 * Q3: Which pattern commonly implements OCP?
 *
 * Answer:
 *
 * Strategy Pattern.
 *
 * Q4: How does Spring use OCP?
 *
 * Answer:
 *
 * New Bean implementations can be added
 * without modifying existing code.
 *
 * 5. Internal Working
 *
 * PaymentProcessor
 *        |
 * ----------------------
 * |                    |
 * UPI            Credit Card
 * |
 * Future:
 * PayPal
 *
 * Existing code unchanged.
 *
 * 6. Memory Representation
 *
 * Heap
 * -----------------------------------
 *
 * PaymentProcessor
 *         |
 * --------------------
 * |                  |
 * UPI          CreditCard
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Not Applicable.
 *
 * Design Principle.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Add functionality by modifying old code.
 *
 * False.
 *
 * Trap 2:
 * OCP eliminates interfaces.
 *
 * False.
 *
 * Trap 3:
 * OCP and SRP are same.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Open Closed Principle
 * - Strategy Based Extension
 *
 * 10. Output
 *
 * Payment Done Using UPI
 *
 * Payment Done Using Credit Card
 *
 * =========================================================
 */
public class OpenClosedPrincipleExample {

    public static void main(String[] args) {

        PaymentProcessor upi =
                new UpiPayment();

        upi.pay();

        PaymentProcessor card =
                new CreditCardPayment();

        card.pay();
    }
}