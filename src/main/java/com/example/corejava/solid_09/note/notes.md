# SOLID Principles Notes

## What is SOLID?

SOLID is a set of 5 Object-Oriented Design Principles introduced by Robert C. Martin (Uncle Bob).

Benefits:

* Clean Code
* Maintainable Code
* Scalable Applications
* Loose Coupling
* Easier Testing

---

# S → Single Responsibility Principle (SRP)

Definition:

A class should have only one reason to change.

One Class

One Responsibility

---

## Bad Example

UserService handles:

* User Registration
* Email Sending
* Report Generation
* Payment Processing

Too many responsibilities.

---

## Good Example

UserService

* Business Logic

EmailService

* Email Logic

UserRepository

* Database Logic

---

## Spring Boot Example

Controller

* Request Handling

Service

* Business Logic

Repository

* Database Access

---

## Interview Shortcut

One Class

One Responsibility

---

# O → Open Closed Principle (OCP)

Definition:

Software entities should be:

Open For Extension

Closed For Modification

---

## Bad Example

```java
if(type.equals("UPI")) {

}
else if(type.equals("CARD")) {

}
else if(type.equals("PAYPAL")) {

}
```

Every new payment method requires code modification.

---

## Good Example

```java
interface PaymentProcessor {

    void pay();
}
```

Implementations:

* UpiPayment
* CreditCardPayment
* PayPalPayment

Add new implementation.

No existing code changes.

---

## Spring Boot Example

NotificationService

Implementations:

* EmailNotificationService
* SmsNotificationService
* PushNotificationService

---

## Interview Shortcut

Add New Features

Without Changing Existing Code

---

# L → Liskov Substitution Principle (LSP)

Definition:

Child objects should replace parent objects without breaking application behavior.

---

## Bad Example

```java
class Bird {

    void fly() {
    }
}

class Penguin extends Bird {

    @Override
    void fly() {

        throw new RuntimeException();
    }
}
```

Penguin breaks Bird contract.

LSP Violated.

---

## Correct Design

```java
abstract class Bird {

}
```

```java
interface Flyable {

    void fly();
}
```

Eagle:

```java
class Eagle
        extends Bird
        implements Flyable {

}
```

Penguin:

```java
class Penguin
        extends Bird {

}
```

---

## Interview Shortcut

Child Must Not Break Parent Contract

---

# I → Interface Segregation Principle (ISP)

Definition:

Clients should not be forced to depend on methods they do not use.

---

## Bad Example

```java
interface Worker {

    void code();

    void cook();
}
```

Developer forced to implement cook().

Chef forced to implement code().

---

## Good Example

```java
interface CodingWorker {

    void code();
}
```

```java
interface CookingWorker {

    void cook();
}
```

---

## Spring Boot Example

Separate Interfaces:

* UserRepository
* EmailService
* PaymentService
* ReportService

---

## Interview Shortcut

Don't Force Unused Methods

---

# D → Dependency Inversion Principle (DIP)

Definition:

High-level modules should not depend on low-level modules.

Both should depend on abstractions.

---

## Bad Example

```java
class UserService {

    private EmailService
            emailService =
            new EmailService();
}
```

Tightly Coupled.

---

## Good Example

```java
class UserService {

    private NotificationService
            notificationService;
}
```

Depends on interface.

---

## Spring Boot Example

```java
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository
            userRepository;
}
```

Depends on abstraction.

---

## DI vs DIP

DIP

* Design Principle

DI

* Implementation Technique

DI helps achieve DIP.

---

## Interview Shortcut

Depend On Interfaces

Not Implementations

---

# SOLID Summary

S

Single Responsibility Principle

One Class

One Responsibility

---

O

Open Closed Principle

Open For Extension

Closed For Modification

---

L

Liskov Substitution Principle

Child Must Not Break Parent Contract

---

I

Interface Segregation Principle

Don't Force Unused Methods

---

D

Dependency Inversion Principle

Depend On Interfaces

Not Implementations

---

# Spring Boot Mapping

Controller

↓

Service

↓

Repository

Uses:

✔ SRP

✔ OCP

✔ LSP

✔ ISP

✔ DIP

---

# Most Important For Interviews

⭐⭐⭐⭐⭐

* SRP
* OCP
* DIP

⭐⭐⭐⭐

* LSP
* ISP

These five principles form the foundation of Spring Boot architecture.
