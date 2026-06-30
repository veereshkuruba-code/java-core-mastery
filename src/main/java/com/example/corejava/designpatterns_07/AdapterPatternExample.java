package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.PayPalPayment;
import com.example.corejava.designpatterns_07.helper.PaymentAdapter;
import com.example.corejava.designpatterns_07.helper.PaymentProcessor;

/**
 * =========================================================
 * Topic: Adapter Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Adapter Pattern is a Structural Design Pattern.
 *
 * It allows two incompatible interfaces to work
 * together.
 *
 * Adapter acts as a bridge between:
 *
 * Existing System
 *        and
 * New System
 *
 * 2. Real-world Example
 *
 * Mobile Charger Adapter
 *
 * Indian Socket
 *       |
 * Adapter
 *       |
 * US Charger
 *
 * Adapter makes incompatible components
 * work together.
 *
 * 3. Important Notes
 *
 * Category:
 *
 * Structural Design Pattern
 *
 * Purpose:
 *
 * Convert one interface into another
 * interface expected by the client.
 *
 * Components:
 *
 * Client
 * Target Interface
 * Adapter
 * Adaptee
 *
 * 4. Interview Questions
 *
 * Q1: What is Adapter Pattern?
 *
 * Answer:
 *
 * Pattern used to connect incompatible
 * interfaces.
 *
 * Q2: Why use Adapter Pattern?
 *
 * Answer:
 *
 * To integrate existing code without
 * modifying it.
 *
 * Q3: Real-world example?
 *
 * Answer:
 *
 * Mobile Charger Adapter.
 *
 * Q4: Which principle does Adapter support?
 *
 * Answer:
 *
 * Open Closed Principle.
 *
 * Q5: Difference between Adapter and Facade?
 *
 * Answer:
 *
 * Adapter:
 * Makes incompatible interfaces compatible.
 *
 * Facade:
 * Simplifies complex subsystem.
 *
 * 5. Internal Working
 *
 * Client
 *    |
 * PaymentProcessor
 *    |
 * PaymentAdapter
 *    |
 * PayPalPayment
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * Client
 *    |
 * PaymentAdapter
 *    |
 * PayPalPayment
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Method Call
 *
 * O(1)
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Adapter modifies existing code.
 *
 * False.
 *
 * Trap 2:
 * Adapter and Factory are same.
 *
 * False.
 *
 * Trap 3:
 * Adapter creates objects.
 *
 * False.
 *
 * Adapter connects interfaces.
 *
 * Trap 4:
 * Adapter improves performance.
 *
 * False.
 *
 * Main goal is compatibility.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Adapter Pattern
 * - Interface Conversion
 * - Third Party Integration
 *
 * 10. Output
 *
 * Payment Processed Using PayPal
 *
 * =========================================================
 */
public class AdapterPatternExample {

    public static void main(String[] args) {

        PaymentProcessor processor =
                new PaymentAdapter(
                        new PayPalPayment()
                );

        processor.processPayment();
    }
}