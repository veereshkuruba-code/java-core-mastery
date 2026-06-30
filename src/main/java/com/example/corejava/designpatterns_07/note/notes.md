# Design Patterns Notes

## What are Design Patterns?

Design Patterns are reusable solutions to common software design problems.

Benefits:

* Reusable Solutions
* Loose Coupling
* Better Maintainability
* Scalable Design
* Industry Best Practices

---

# Types of Design Patterns

## Creational Patterns

Object Creation

Examples:

* Singleton
* Factory
* Builder
* Prototype

---

## Structural Patterns

Object Composition

Examples:

* Adapter
* Decorator

---

## Behavioral Patterns

Object Communication

Examples:

* Strategy
* Observer

---

# Singleton Pattern

Purpose:

Allow only one object throughout application.

Implementation Steps:

1. Private Constructor
2. Static Instance Variable
3. Public getInstance()

Example:

```java
Singleton singleton =
        Singleton.getInstance();
```

Use Cases:

* Logger
* Cache Manager
* Configuration Manager

Advantages:

* Single Instance
* Global Access

Disadvantages:

* Difficult Testing
* Thread Safety Issues

---

# Factory Pattern

Purpose:

Create objects without exposing creation logic.

Example:

```java
Shape shape =
        ShapeFactory.getShape("CIRCLE");
```

Advantages:

* Loose Coupling
* Centralized Creation

Use Cases:

* BeanFactory
* ApplicationContext

---

# Builder Pattern

Purpose:

Create complex objects step by step.

Problem Solved:

Telescoping Constructor Problem

Example:

```java
Employee employee =
        Employee.builder()
                .id(1)
                .name("Veeresh")
                .build();
```

Advantages:

* Readability
* Flexible Construction

Real Example:

* Lombok @Builder
* StringBuilder

---

# Prototype Pattern

Purpose:

Create objects by cloning existing objects.

Example:

```java
Employee clone =
        (Employee) original.clone();
```

Advantages:

* Faster Object Creation

Types:

* Shallow Copy
* Deep Copy

---

# Shallow Copy

Parent object copied.

Nested object references shared.

Example:

```text
emp1 ----+
         |
         v
      Address

emp2 ----+
```

Changing Address affects both objects.

---

# Deep Copy

Parent object copied.

Nested objects also copied.

Example:

```text
emp1 --> Address1

emp2 --> Address2
```

Changing one object does not affect another.

---

# Adapter Pattern

Purpose:

Connect incompatible interfaces.

Example:

```text
Mobile Charger
      |
Adapter
      |
Wall Socket
```

Use Cases:

* Third Party Integrations
* Payment Gateways

---

# Strategy Pattern

Purpose:

Select behavior at runtime.

Example:

```java
PaymentStrategy strategy =
        new UpiPayment();
```

Advantages:

* Eliminates if-else
* Open Closed Principle

Real Example:

* Payment Systems
* Spring Security

---

# Observer Pattern

Purpose:

Notify multiple objects automatically.

Example:

```text
YouTube Channel
      |
Subscribers
```

Use Cases:

* Event Listeners
* Kafka Consumers
* Notifications

Advantages:

* Loose Coupling
* Dynamic Subscription

---

# Decorator Pattern

Purpose:

Add functionality dynamically.

Example:

```java
new SugarDecorator(
        new MilkDecorator(
                new BasicCoffee()
        )
);
```

Real JDK Example:

```java
new BufferedInputStream(
        new FileInputStream("file.txt")
);
```

Advantages:

* Runtime Behavior Addition
* Avoids Class Explosion

---

# Dependency Injection Pattern

Purpose:

Provide dependencies from outside.

Bad:

```java
private EmailService emailService =
        new EmailService();
```

Good:

```java
public NotificationService(
        MessageService messageService) {

}
```

Advantages:

* Loose Coupling
* Easy Testing
* Better Maintainability

---

# DI vs IoC

IoC

* Principle

DI

* Technique

DI is one way to achieve IoC.

---

# Most Important Patterns For Interviews

⭐⭐⭐⭐⭐

* Singleton
* Factory
* Builder
* Strategy
* Dependency Injection

⭐⭐⭐⭐

* Observer
* Adapter

⭐⭐⭐

* Decorator

⭐⭐

* Prototype
