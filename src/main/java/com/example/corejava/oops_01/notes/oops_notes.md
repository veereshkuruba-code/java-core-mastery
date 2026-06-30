# OOPS Notes

## 1. Class vs Object

### Class
- Blueprint of object
- Logical entity
- No memory allocated

### Object
- Instance of class
- Physical entity
- Memory allocated

Example:
Class -> Car
Object -> BMW

---------------------------------------------------

## 2. Encapsulation

### Definition
Binding data and methods into single unit.

### Achieved By
- private variables
- public getters/setters

### Advantages
- Data hiding
- Security
- Better maintainability

---------------------------------------------------

## 3. Inheritance

### Definition
One class acquires properties of another class.

### Keyword
extends

### Types
- Single
- Multilevel
- Hierarchical

### Advantages
- Code reuse
- Cleaner code

---------------------------------------------------

## 4. Polymorphism

### Definition
One thing behaving in multiple forms.

### Types
1. Compile-time
    - Method Overloading

2. Runtime
    - Method Overriding

---------------------------------------------------

## 5. Abstraction

### Definition
Hiding implementation details.

### Achieved By
- Abstract class
- Interface

---------------------------------------------------

## 6. Interface vs Abstract Class

### Interface
- 100% abstraction
- supports multiple inheritance

### Abstract Class
- partial abstraction
- can have constructors

---------------------------------------------------

## 7. Composition vs Inheritance

### Composition
HAS-A relationship

Example:
Car HAS-A Engine

### Inheritance
IS-A relationship

Example:
Dog IS-A Animal

---------------------------------------------------

## 8. Immutable Class

### Definition
Object state cannot be changed.

### Rules
- class final
- variables private final
- no setters

Example:
String

---------------------------------------------------

## 9. equals() and hashCode()

### equals()
Used for content comparison.

### hashCode()
Returns integer hash value.

### Rule
If equals() is overridden,
hashCode() must also be overridden.

---------------------------------------------------

## 10. String vs StringBuilder vs StringBuffer

### String
Immutable

### StringBuilder
Mutable
Not thread-safe
Fast

### StringBuffer
Mutable
Thread-safe
Slow

---------------------------------------------------

## 11. Pass By Value

Java is always pass by value.

Object reference copy is passed.

---------------------------------------------------

## 12. final finally finalize

### final
Keyword

### finally
Block used in exception handling

### finalize
Method called before garbage collection

---------------------------------------------------

## 13. Checked vs Unchecked Exception

### Checked Exception
Compile-time checking

Example:
IOException

### Unchecked Exception
Runtime exception

Example:
NullPointerException