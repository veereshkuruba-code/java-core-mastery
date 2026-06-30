# Exceptions Interview Questions

## Basic Questions

### 1. What is Exception?

An unexpected event that disrupts normal program flow.

---

### 2. What is Throwable?

Root class of Java Exception hierarchy.

---

### 3. Difference between Error and Exception?

Error:

* JVM related
* Usually unrecoverable

Exception:

* Application related
* Can be handled

---

### 4. Can we catch Error?

Yes, but generally not recommended.

---

### 5. What are Checked Exceptions?

Exceptions checked at compile time.

Examples:

* IOException
* SQLException

---

### 6. What are Unchecked Exceptions?

Exceptions checked at runtime.

Examples:

* NullPointerException
* ArithmeticException

---

### 7. Checked vs Unchecked Exception?

Checked:

* Compile-time
* Mandatory handling

Unchecked:

* Runtime
* Optional handling

---

### 8. Parent class of Unchecked Exceptions?

RuntimeException

---

### 9. Parent class of all Exceptions?

Throwable

---

## try-catch-finally

### 10. Purpose of try block?

Contains risky code.

---

### 11. Purpose of catch block?

Handles exceptions.

---

### 12. Purpose of finally block?

Resource cleanup.

---

### 13. Is finally mandatory?

No.

---

### 14. Will finally execute if exception occurs?

Yes.

---

### 15. Will finally execute after return statement?

Yes.

---

### 16. When will finally not execute?

* System.exit()
* JVM crash

---

## throw vs throws

### 17. What is throw?

Used to explicitly throw exception.

Example:

```java
throw new RuntimeException();
```

---

### 18. What is throws?

Used to declare exception.

Example:

```java
public void readFile()
        throws IOException
```

---

### 19. Difference between throw and throws?

throw:

* Method body
* Throws exception

throws:

* Method signature
* Declares exception

---

### 20. Can throws declare multiple exceptions?

Yes.

---

### 21. Can throw throw multiple exceptions?

No.

---

## Custom Exception

### 22. What is Custom Exception?

User-defined exception.

---

### 23. Why create Custom Exceptions?

Business-specific error handling.

---

### 24. How to create Checked Custom Exception?

```java
class MyException
        extends Exception {
}
```

---

### 25. How to create Unchecked Custom Exception?

```java
class MyException
        extends RuntimeException {
}
```

---

## Exception Propagation

### 26. What is Exception Propagation?

Passing exception from called method to calling method.

---

### 27. In which direction does propagation happen?

Bottom to top.

---

### 28. What happens if exception is not handled?

JVM terminates application.

---

## Multiple Catch

### 29. Can one try block have multiple catch blocks?

Yes.

---

### 30. Why should child catch come before parent catch?

Otherwise child catch becomes unreachable.

---

### 31. What happens if Exception catch comes first?

Compile-time error.

---

## Try-With-Resources

### 32. What is Try-With-Resources?

Automatic resource management feature.

---

### 33. Which interface is required?

AutoCloseable

---

### 34. Why use Try-With-Resources?

Prevents resource leaks.

---

### 35. Is finally required with Try-With-Resources?

No.

---

## Frequently Asked Runtime Exceptions

### 36. What causes NullPointerException?

Accessing member on null reference.

---

### 37. What causes ArithmeticException?

Arithmetic error such as divide by zero.

---

### 38. What causes NumberFormatException?

Invalid String to Number conversion.

---

### 39. What causes ArrayIndexOutOfBoundsException?

Accessing invalid array index.

---

### 40. What causes IllegalArgumentException?

Passing invalid method argument.

---

# Top Interview Questions

1. Throwable vs Exception vs Error
2. Checked vs Unchecked Exception
3. try-catch-finally
4. Will finally always execute?
5. throw vs throws
6. Custom Exception
7. Exception Propagation
8. Multiple Catch Blocks
9. Try-With-Resources
10. RuntimeException vs Exception
