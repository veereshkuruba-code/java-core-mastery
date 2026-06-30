# Java 8 Interview Questions

## Lambda & Functional Interfaces

### 1. What is Lambda Expression?

A concise way to implement Functional Interfaces.

---

### 2. Why were Lambda Expressions introduced?

To reduce boilerplate code and support functional programming.

---

### 3. What is Functional Interface?

An interface containing exactly one abstract method.

---

### 4. Is @FunctionalInterface mandatory?

No.

It is optional but recommended.

---

### 5. Can Functional Interface have default methods?

Yes.

---

### 6. Can Functional Interface have static methods?

Yes.

---

### 7. Name common Functional Interfaces.

* Predicate
* Function
* Consumer
* Supplier
* Runnable
* Callable

---

## Method Reference

### 8. What is Method Reference?

Shorter form of Lambda Expression.

---

### 9. Types of Method References?

* Static Method Reference
* Instance Method Reference
* Constructor Reference

---

### 10. Can every Lambda be converted to Method Reference?

No.

Only if Lambda directly calls an existing method.

---

## Predicate

### 11. What is Predicate?

Input -> Boolean

---

### 12. What is Predicate's abstract method?

```java
boolean test(T t)
```

---

### 13. Use cases of Predicate?

Filtering and validation.

---

## Function

### 14. What is Function?

Input -> Output

---

### 15. What is Function's abstract method?

```java
R apply(T t)
```

---

### 16. Predicate vs Function?

Predicate:

```text
Input -> Boolean
```

Function:

```text
Input -> Output
```

---

## Consumer

### 17. What is Consumer?

Input -> No Output

---

### 18. Consumer abstract method?

```java
void accept(T t)
```

---

## Supplier

### 19. What is Supplier?

No Input -> Output

---

### 20. Supplier abstract method?

```java
T get()
```

---

### 21. Consumer vs Supplier?

Consumer:

```text
Input -> Nothing
```

Supplier:

```text
Nothing -> Output
```

---

## Optional

### 22. Why Optional?

To reduce NullPointerException.

---

### 23. Difference between of() and ofNullable()?

of():

* Null not allowed

ofNullable():

* Null allowed

---

### 24. Difference between orElse() and orElseGet()?

orElse():

* Eager evaluation

orElseGet():

* Lazy evaluation

---

### 25. Is Optional Serializable?

No.

---

### 26. Should Optional be used in Entity fields?

No.

Prefer using Optional as return type.

---

## Stream API

### 27. What is Stream API?

Framework for processing collections in functional style.

---

### 28. Is Stream a data structure?

No.

---

### 29. Can Stream modify original collection?

No.

---

### 30. Can Stream be reused?

No.

---

### 31. What are Intermediate Operations?

Operations returning Stream.

Examples:

* filter()
* map()
* sorted()

---

### 32. What are Terminal Operations?

Operations producing final result.

Examples:

* collect()
* count()
* reduce()

---

### 33. Why are Intermediate Operations lazy?

Execution happens only after terminal operation.

---

### 34. map() vs flatMap()?

map():

One-to-one transformation.

flatMap():

Flattens nested structures.

---

### 35. limit() vs skip()?

limit():

Returns first N elements.

skip():

Skips first N elements.

---

### 36. distinct() purpose?

Removes duplicates.

---

### 37. sorted() purpose?

Sorts stream elements.

---

## Collectors

### 38. What is Collectors?

Utility class used with collect().

---

### 39. groupingBy() vs partitioningBy()?

groupingBy():

Multiple groups.

partitioningBy():

Only true/false groups.

---

### 40. toList() vs toSet()?

toList():

Allows duplicates.

toSet():

Removes duplicates.

---

### 41. What does joining() do?

Combines strings into a single string.

---

## Date Time API

### 42. Why new Date Time API?

Old Date and Calendar APIs were mutable and not thread-safe.

---

### 43. Is LocalDate immutable?

Yes.

---

### 44. Is LocalDate thread-safe?

Yes.

---

### 45. Period vs Duration?

Period:

Date-based.

Duration:

Time-based.

---

### 46. Difference between LocalDate and LocalDateTime?

LocalDate:

Date only.

LocalDateTime:

Date and time.

---

## CompletableFuture

### 47. Why CompletableFuture?

Supports asynchronous programming and task chaining.

---

### 48. Future vs CompletableFuture?

Future:

Basic asynchronous result.

CompletableFuture:

Supports chaining and callbacks.

---

### 49. thenApply() vs thenAccept()?

thenApply():

Returns transformed result.

thenAccept():

Consumes result.

---

### 50. get() vs join()?

get():

Checked exception.

join():

Unchecked exception.

---

# Most Asked Java 8 Questions

1. Functional Interface
2. Predicate vs Function vs Consumer vs Supplier
3. Optional.of() vs Optional.ofNullable()
4. orElse() vs orElseGet()
5. Stream API Pipeline
6. map() vs flatMap()
7. Intermediate vs Terminal Operations
8. groupingBy() vs partitioningBy()
9. Date Time API
10. CompletableFuture
