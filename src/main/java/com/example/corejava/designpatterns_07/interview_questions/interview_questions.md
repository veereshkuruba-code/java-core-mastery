# Design Patterns Interview Questions

## Basics

### 1. What is a Design Pattern?

Reusable solution to a common software design problem.

---

### 2. Why use Design Patterns?

* Better Maintainability
* Reusability
* Loose Coupling
* Scalable Design

---

### 3. Types of Design Patterns?

* Creational
* Structural
* Behavioral

---

# Singleton Pattern

### 4. What is Singleton Pattern?

Allows only one object in JVM.

---

### 5. Why private constructor?

To prevent object creation using new keyword.

---

### 6. How to make Singleton thread-safe?

* synchronized
* Double Checked Locking
* Bill Pugh Singleton
* Enum Singleton

---

### 7. Best Singleton implementation?

Bill Pugh Singleton or Enum Singleton.

---

### 8. How can Singleton be broken?

* Reflection
* Serialization
* Cloning

---

# Factory Pattern

### 9. What is Factory Pattern?

Creates objects without exposing creation logic.

---

### 10. Why use Factory Pattern?

To reduce tight coupling.

---

### 11. Factory vs Singleton?

Factory:

Creates Objects

Singleton:

Restricts Object Creation

---

### 12. Where is Factory used in Spring?

* BeanFactory
* ApplicationContext

---

# Builder Pattern

### 13. What is Builder Pattern?

Creates complex objects step by step.

---

### 14. What problem does Builder solve?

Telescoping Constructor Problem.

---

### 15. Is Lombok @Builder based on Builder Pattern?

Yes.

---

### 16. JDK example of Builder Pattern?

StringBuilder

---

# Prototype Pattern

### 17. What is Prototype Pattern?

Creates objects by cloning existing objects.

---

### 18. Why use Prototype Pattern?

Avoid expensive object creation.

---

### 19. What is Shallow Copy?

Copies references.

Nested objects are shared.

---

### 20. What is Deep Copy?

Creates completely independent objects.

---

### 21. Cloneable vs clone()?

Cloneable:

Marker Interface

clone():

Method of Object class

---

# Adapter Pattern

### 22. What is Adapter Pattern?

Connects incompatible interfaces.

---

### 23. Real-world example?

Mobile Charger Adapter.

---

### 24. Adapter vs Facade?

Adapter:

Makes interfaces compatible.

Facade:

Simplifies subsystem.

---

### 25. Where is Adapter Pattern used?

Third-party integrations.

---

# Strategy Pattern

### 26. What is Strategy Pattern?

Changes behavior at runtime.

---

### 27. Why use Strategy Pattern?

Avoid large if-else blocks.

---

### 28. Strategy vs Factory?

Strategy:

Changes behavior.

Factory:

Creates objects.

---

### 29. Which SOLID principle does Strategy support?

Open Closed Principle.

---

### 30. Real-world example?

Payment Gateway Selection.

---

# Observer Pattern

### 31. What is Observer Pattern?

One-to-many notification mechanism.

---

### 32. Real-world example?

YouTube Subscribers.

---

### 33. Where is Observer Pattern used?

* Spring Events
* Kafka
* RabbitMQ
* Notifications

---

### 34. Observer vs Strategy?

Observer:

Notification.

Strategy:

Behavior Selection.

---

# Decorator Pattern

### 35. What is Decorator Pattern?

Adds behavior dynamically.

---

### 36. Decorator vs Inheritance?

Decorator:

Runtime behavior.

Inheritance:

Compile-time behavior.

---

### 37. Real JDK examples?

* BufferedInputStream
* BufferedReader
* DataInputStream

---

### 38. Why use Decorator?

Avoid class explosion.

---

# Dependency Injection

### 39. What is Dependency Injection?

Providing dependencies from outside.

---

### 40. Why use DI?

Reduce tight coupling.

---

### 41. Types of Dependency Injection?

* Constructor Injection
* Setter Injection
* Field Injection

---

### 42. Which DI type is recommended?

Constructor Injection.

---

### 43. DI vs IoC?

IoC:

Principle

DI:

Implementation Technique

---

### 44. How does Spring implement DI?

Using IoC Container.

---

# Most Asked Interview Questions

1. What is Singleton Pattern?
2. How to make Singleton thread-safe?
3. Factory vs Singleton?
4. Builder Pattern and Lombok @Builder?
5. Shallow Copy vs Deep Copy?
6. Strategy Pattern Real Example?
7. Observer Pattern in Spring?
8. Decorator Pattern JDK Example?
9. Dependency Injection vs IoC?
10. Constructor Injection vs Field Injection?
