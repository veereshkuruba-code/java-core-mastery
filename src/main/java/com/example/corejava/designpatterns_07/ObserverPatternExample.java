package com.example.corejava.designpatterns_07;

import com.example.corejava.designpatterns_07.helper.EmailSubscriber;
import com.example.corejava.designpatterns_07.helper.MobileSubscriber;
import com.example.corejava.designpatterns_07.helper.StockMarket;

/**
 * =========================================================
 * Topic: Observer Design Pattern Example
 * =========================================================
 *
 * 1. Definition
 *
 * Observer Pattern is a Behavioral Design Pattern.
 *
 * It defines a one-to-many dependency between
 * objects.
 *
 * When one object changes its state,
 * all dependent objects are automatically
 * notified.
 *
 * Category:
 *
 * Behavioral Design Pattern
 *
 * 2. Real-world Example
 *
 * Stock Market Application
 *
 * Stock Price Changes
 *          |
 *          v
 * Investors Notified
 *
 * Examples:
 *
 * - Stock Market Updates
 * - YouTube Subscribers
 * - Email Notifications
 * - Spring Events
 * - Kafka Consumers
 *
 * 3. Important Notes
 *
 * Components:
 *
 * Subject
 * Observer
 * Concrete Subject
 * Concrete Observer
 *
 * Benefits:
 *
 * - Loose Coupling
 * - Easy Notification Mechanism
 * - Dynamic Subscription
 *
 * 4. Interview Questions
 *
 * Q1: What is Observer Pattern?
 *
 * Answer:
 *
 * Pattern where one object notifies
 * multiple dependent objects.
 *
 * Q2: Why use Observer Pattern?
 *
 * Answer:
 *
 * To achieve loose coupling between
 * publisher and subscribers.
 *
 * Q3: Real-world example?
 *
 * Answer:
 *
 * YouTube Subscription.
 *
 * Q4: Where is Observer Pattern used?
 *
 * Answer:
 *
 * Spring Events
 * Event Listeners
 * Kafka
 * RabbitMQ
 *
 * Q5: Difference between Observer and Strategy?
 *
 * Answer:
 *
 * Observer:
 * Notification mechanism.
 *
 * Strategy:
 * Behavior selection.
 *
 * 5. Internal Working
 *
 * StockMarket
 *      |
 * +-----------+
 * |           |
 * Email    Mobile
 *
 * Stock Price Changed
 *      |
 * Notify All Observers
 *
 * 6. Memory Representation
 *
 * Heap Memory
 * -----------------------------------
 *
 * StockMarket
 *      |
 * List<Observer>
 *
 *      |
 * +-----------+
 * |           |
 * Email    Mobile
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Subscribe     -> O(1)
 * Unsubscribe   -> O(n)
 * Notify All    -> O(n)
 *
 * n = Number of Observers
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * Observer and Strategy are same.
 *
 * False.
 *
 * Trap 2:
 * Subject knows observer internals.
 *
 * False.
 *
 * Trap 3:
 * Observer Pattern is tightly coupled.
 *
 * False.
 *
 * Trap 4:
 * Only one observer can subscribe.
 *
 * False.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Observer Pattern
 * - Subscription
 * - Notification
 *
 * 10. Output
 *
 * Email Notification:
 * Stock Price Updated To 1000
 *
 * Mobile Notification:
 * Stock Price Updated To 1000
 *
 * =========================================================
 */
public class ObserverPatternExample {

    public static void main(String[] args) {

        StockMarket stockMarket =
                new StockMarket();

        stockMarket.subscribe(
                new EmailSubscriber()
        );

        stockMarket.subscribe(
                new MobileSubscriber()
        );

        stockMarket.setStockPrice(6969);
    }
}