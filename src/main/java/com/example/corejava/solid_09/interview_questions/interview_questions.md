# SOLID Interview Questions

## Basics

### 1. What is SOLID?

A set of five design principles for writing maintainable and scalable software.

---

### 2. Who introduced SOLID?

Robert C. Martin (Uncle Bob)

---

### 3. Benefits of SOLID?

* Loose Coupling
* Maintainability
* Scalability
* Testability

---

# SRP

### 4. What is Single Responsibility Principle?

A class should have only one reason to change.

---

### 5. Why is SRP important?

Improves maintainability and readability.

---

### 6. How does Spring Boot follow SRP?

Controller

* Request Handling

Service

* Business Logic

Repository

* Database Access

---

### 7. Example of SRP violation?

One class handling:

* Database
* Email
* Reporting
* Payment

---

# OCP

### 8. What is Open Closed Principle?

Open For Extension

Closed For Modification

---

### 9. Why use OCP?

To add new functionality without changing existing code.

---

### 10. Which design pattern supports OCP?

Strategy Pattern.

---

### 11. Real-world example of OCP?

Payment Gateway Implementations.

---

### 12. How does Spring follow OCP?

Adding new bean implementations without changing existing code.

---

# LSP

### 13. What is Liskov Substitution Principle?

Child should replace parent without breaking behavior.

---

### 14. What is the Bird-Penguin problem?

Bird promises fly().

Penguin cannot fly.

Contract broken.

---

### 15. How do you fix LSP violations?

Move behavior into separate interfaces.

---

### 16. Common sign of LSP violation?

```java
throw new UnsupportedOperationException();
```

---

### 17. Interview shortcut for LSP?

Child Must Not Break Parent Contract.

---

# ISP

### 18. What is Interface Segregation Principle?

Don't force classes to implement methods they don't need.

---

### 19. What is a fat interface?

Large interface with unrelated methods.

---

### 20. How do you achieve ISP?

Split large interfaces into smaller focused interfaces.

---

### 21. Real-world example?

Developer should not implement cook().

Chef should not implement code().

---

### 22. How does Spring use ISP?

Focused repository and service interfaces.

---

# DIP

### 23. What is Dependency Inversion Principle?

Depend on abstractions, not implementations.

---

### 24. Why is DIP important?

Reduces tight coupling.

---

### 25. What is a high-level module?

Business logic classes.

Example:

UserService

---

### 26. What is a low-level module?

Implementation details.

Example:

EmailService

---

### 27. How does Spring implement DIP?

Using Dependency Injection.

---

### 28. Difference between DI and DIP?

DIP

* Principle

DI

* Technique

---

### 29. Which injection type is recommended?

Constructor Injection.

---

### 30. Why prefer interfaces?

Supports loose coupling and extensibility.

---

# Most Asked Interview Questions

### 31. Explain SOLID principles with examples.

---

### 32. Which SOLID principle is most used in Spring Boot?

Dependency Inversion Principle.

---

### 33. Which SOLID principle is implemented by Strategy Pattern?

Open Closed Principle.

---

### 34. Which SOLID principle is violated by huge service classes?

Single Responsibility Principle.

---

### 35. Which SOLID principle is violated by UnsupportedOperationException?

Liskov Substitution Principle.

---

### 36. Which SOLID principle is violated by large interfaces?

Interface Segregation Principle.

---

### 37. Which SOLID principle is achieved using Dependency Injection?

Dependency Inversion Principle.

---

# One-Line Revision

SRP

One Class

One Responsibility

---

OCP

Open For Extension

Closed For Modification

---

LSP

Child Must Not Break Parent Contract

---

ISP

Don't Force Unused Methods

---

DIP

Depend On Interfaces

Not Implementations

---

# Final Interview Revision

S → Single Responsibility Principle

O → Open Closed Principle

L → Liskov Substitution Principle

I → Interface Segregation Principle

D → Dependency Inversion Principle
