package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.CreditCardPayment;
import com.example.corejava.designpatterns_07.helper.PaymentContext;
import com.example.corejava.designpatterns_07.helper.PaymentStrategy;
import com.example.corejava.designpatterns_07.helper.UpiPayment;

/**
 * =========================================================
 * Topic: Strategy Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Strategy Pattern is a Behavioral Design Pattern.
 *
 * It allows selecting an algorithm or behavior
 * at runtime.
 *
 * Instead of using multiple if-else conditions,
 * different strategies are encapsulated into
 * separate classes.
 *
 * 2. Real-world Example
 *
 * Payment System
 *
 * User chooses:
 *
 * - UPI
 * - Credit Card
 * - Debit Card
 * - Net Banking
 *
 * Payment process changes based on selected
 * payment method.
 *
 * Strategy Pattern helps switch behavior
 * dynamically.
 *
 * 3. Important Notes
 *
 * Category:
 *
 * Behavioral Design Pattern
 *
 * Components:
 *
 * Strategy Interface
 * Concrete Strategies
 * Context Class
 *
 * Benefits:
 *
 * - Open Closed Principle
 * - Loose Coupling
 * - Easy Maintenance
 * - Runtime Behavior Change
 *
 * 4. Interview Questions
 *
 * Q1: What is Strategy Pattern?
 *
 * Answer:
 *
 * Pattern used to select behavior
 * dynamically at runtime.
 *
 * Q2: Why use Strategy Pattern?
 *
 * Answer:
 *
 * To avoid large if-else or switch statements.
 *
 * Q3: Which SOLID Principle does it support?
 *
 * Answer:
 *
 * Open Closed Principle.
 *
 * Q4: Difference between Strategy and Factory?
 *
 * Answer:
 *
 * Factory:
 * Creates Objects.
 *
 * Strategy:
 * Changes Behavior.
 *
 * Q5: Where is Strategy Pattern used?
 *
 * Answer:
 *
 * Spring Framework
 * Collections.sort()
 * Payment Gateways
 *
 * 5. Internal Working
 *
 * Client
 *    |
 * Context
 *    |
 * Strategy Interface
 *    |
 * +----------------+
 * |                |
 * UPI         CreditCard
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * ------------------------------------
 *
 * PaymentContext
 *       |
 * PaymentStrategy
 *       |
 * +---------------+
 * |               |
 * UPI      CreditCard
 *
 * ------------------------------------
 *
 * 7. Time Complexity
 *
 * Strategy Selection
 *
 * O(1)
 *
 * Execution depends on algorithm.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Strategy Pattern creates objects.
 *
 * False.
 *
 * Strategy changes behavior.
 *
 * Trap 2:
 * Strategy and Adapter are same.
 *
 * False.
 *
 * Trap 3:
 * Strategy requires if-else.
 *
 * False.
 *
 * Eliminates if-else.
 *
 * Trap 4:
 * Behavior cannot change at runtime.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Strategy Pattern
 * - Runtime Behavior Change
 * - Payment Processing
 *
 * 10. Output
 *
 * Payment Done Using UPI
 *
 * Payment Done Using Credit Card
 *
 * =========================================================
 */
public class StrategyPatternExample {

    public static void main(String[] args) {

        PaymentStrategy upiPayment =
                new UpiPayment();

        PaymentContext paymentContext =
                new PaymentContext(upiPayment);

        paymentContext.pay();

        PaymentStrategy creditCardPayment =
                new CreditCardPayment();

        paymentContext =
                new PaymentContext(
                        creditCardPayment
                );

        paymentContext.pay();
    }
}