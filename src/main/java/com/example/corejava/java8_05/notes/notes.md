# Java 8 Notes

## Why Java 8?

Java 8 introduced Functional Programming concepts and Stream Processing.

Major Features:

* Lambda Expressions
* Functional Interfaces
* Method References
* Stream API
* Optional
* Date Time API
* CompletableFuture

---

# Lambda Expression

Provides implementation of Functional Interface.

Syntax:

```java
(parameters) -> expression
```

Example:

```java
(a, b) -> a + b
```

Benefits:

* Less boilerplate code
* Better readability

---

# Functional Interface

Interface containing exactly one abstract method.

Example:

```java
@FunctionalInterface
public interface Calculator {

    int add(int a, int b);
}
```

Common Functional Interfaces:

* Runnable
* Callable
* Predicate
* Function
* Consumer
* Supplier

---

# Method Reference

Shorthand form of Lambda Expression.

Example:

```java
System.out::println
```

Types:

* Static Method Reference
* Instance Method Reference
* Constructor Reference

---

# Predicate

Input -> Boolean

Method:

```java
boolean test(T t)
```

Example:

```java
Predicate<Integer> p =
        num -> num > 10;
```

Use Cases:

* Filtering
* Validation

---

# Function

Input -> Output

Method:

```java
R apply(T t)
```

Example:

```java
Function<Integer, Integer> f =
        num -> num * 2;
```

Use Cases:

* Transformation
* Mapping

---

# Consumer

Input -> No Output

Method:

```java
void accept(T t)
```

Example:

```java
Consumer<String> c =
        System.out::println;
```

Use Cases:

* Printing
* Logging
* Notifications

---

# Supplier

No Input -> Output

Method:

```java
T get()
```

Example:

```java
Supplier<String> s =
        () -> "Java";
```

Use Cases:

* OTP Generation
* UUID Generation
* Lazy Initialization

---

# Optional

Container object that may or may not contain a value.

Purpose:

Prevent NullPointerException.

Factory Methods:

```java
Optional.of()
Optional.ofNullable()
Optional.empty()
```

Important Methods:

```java
get()
isPresent()
ifPresent()
orElse()
orElseGet()
orElseThrow()
```

---

# Stream API

Processes collections in a functional style.

Pipeline:

```text
Source
↓
Intermediate Operations
↓
Terminal Operations
```

Example:

```java
numbers.stream()
       .filter(n -> n > 10)
       .map(n -> n * 2)
       .forEach(System.out::println);
```

---

# Intermediate Operations

Returns Stream.

Lazy Operations.

Examples:

```java
filter()
map()
flatMap()
distinct()
sorted()
limit()
skip()
peek()
```

---

# Terminal Operations

Produces final result.

Examples:

```java
forEach()
collect()
count()
findFirst()
reduce()
min()
max()
```

---

# Collectors

Used with collect() terminal operation.

Common Collectors:

```java
toList()
toSet()
groupingBy()
partitioningBy()
joining()
counting()
```

---

# map() vs flatMap()

map():

```text
[[A,B],[C,D]]
↓
[[A,B],[C,D]]
```

flatMap():

```text
[[A,B],[C,D]]
↓
[A,B,C,D]
```

---

# Date Time API

Package:

```java
java.time
```

Important Classes:

```java
LocalDate
LocalTime
LocalDateTime
Period
Duration
DateTimeFormatter
```

Advantages:

* Immutable
* Thread-safe

---

# Period vs Duration

Period:

```java
Years
Months
Days
```

Duration:

```java
Hours
Minutes
Seconds
```

---

# CompletableFuture

Advanced Future implementation.

Features:

```java
supplyAsync()
thenApply()
thenAccept()
thenCombine()
exceptionally()
```

Advantages:

* Async Programming
* Task Chaining
* Non-blocking Operations

---

# Java 8 Functional Interfaces Summary

Predicate

```text
Input -> Boolean
```

Function

```text
Input -> Output
```

Consumer

```text
Input -> Nothing
```

Supplier

```text
Nothing -> Output
```
