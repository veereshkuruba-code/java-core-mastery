# OOPS Interview Questions

## Class vs Object

Q1. What is a class?
Answer:
Blueprint used to create objects.

Q2. What is an object?
Answer:
Instance of class.

Q3. Difference between class and object?

| Class | Object |
|------|------|
| Blueprint | Instance |
| Logical | Physical |
| No memory | Memory allocated |

---------------------------------------------------

## Encapsulation

Q1. What is encapsulation?
Answer:
Wrapping data and methods together.

Q2. Why use encapsulation?
Answer:
For security and data hiding.

Q3. How to achieve encapsulation?
Answer:
Using private variables and getters/setters.

---------------------------------------------------

## Inheritance

Q1. What is inheritance?
Answer:
Acquiring properties from parent class.

Q2. Which keyword is used?
Answer:
extends

Q3. Advantages of inheritance?
Answer:
- Code reuse
- Cleaner code

---------------------------------------------------

## Polymorphism

Q1. What is polymorphism?
Answer:
One object behaving differently.

Q2. Types of polymorphism?
Answer:
- Method overloading
- Method overriding

Q3. Difference between overloading and overriding?

| Overloading | Overriding |
|-------------|------------|
| Compile time | Runtime |
| Same method name | Same method implementation |

---------------------------------------------------

## Abstraction

Q1. What is abstraction?
Answer:
Hiding implementation details.

Q2. How to achieve abstraction?
Answer:
- Abstract class
- Interface

---------------------------------------------------

## Interface vs Abstract Class

Q1. Difference between interface and abstract class?

| Interface | Abstract Class |
|-----------|----------------|
| Full abstraction | Partial abstraction |
| Multiple inheritance | Single inheritance |

---------------------------------------------------

## Immutable Class

Q1. What is immutable class?
Answer:
Object state cannot change after creation.

Q2. Example?
Answer:
String class.

---------------------------------------------------

## equals() and hashCode()

Q1. Why override hashCode() when equals() is overridden?
Answer:
To maintain contract between equals and hashCode.

---------------------------------------------------

## String vs StringBuilder vs StringBuffer

Q1. Which is thread-safe?
Answer:
StringBuffer

Q2. Which is fastest?
Answer:
StringBuilder

---------------------------------------------------

## final finally finalize

Q1. Difference between final finally finalize?

| final | finally | finalize |
|-------|---------|----------|
| keyword | block | method |

---------------------------------------------------

## Checked vs Unchecked Exception

Q1. Difference between checked and unchecked exception?

| Checked | Unchecked |
|---------|-----------|
| Compile time | Runtime |
| IOException | NullPointerException |