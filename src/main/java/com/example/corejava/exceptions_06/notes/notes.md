# Exceptions Notes

## What is Exception?

An Exception is an unexpected event that disrupts the normal flow of a program.

Examples:

* Division by zero
* File not found
* Null reference access
* Database connection failure

---

# Exception Hierarchy

Object
|
Throwable
|
+----------------+
|                |
Error        Exception
|
RuntimeException

---

# Throwable

Root class of Java Exception hierarchy.

Subclasses:

* Error
* Exception

---

# Error

Represents serious JVM problems.

Examples:

* OutOfMemoryError
* StackOverflowError

Usually not recoverable.

---

# Exception

Represents application-level problems.

Can be handled using:

* try-catch
* throws

---

# Checked Exception

Checked at compile time.

Compiler forces handling.

Examples:

* IOException
* SQLException
* FileNotFoundException

Handling:

```java
try {
} catch (Exception e) {
}
```

or

```java
public void readFile()
        throws IOException
```

---

# Unchecked Exception

Checked at runtime.

Compiler does not force handling.

Parent:

RuntimeException

Examples:

* NullPointerException
* ArithmeticException
* NumberFormatException
* ArrayIndexOutOfBoundsException

---

# Checked vs Unchecked

Checked Exception

* Compile-time checking
* Must handle
* Extends Exception

Unchecked Exception

* Runtime checking
* Optional handling
* Extends RuntimeException

---

# try-catch-finally

try

Contains risky code.

catch

Handles exception.

finally

Cleanup code.

Example:

```java
try {

} catch(Exception e) {

} finally {

}
```

---

# finally Block

Executes regardless of exception occurrence.

Used for:

* Closing files
* Closing DB connections
* Resource cleanup

finally may not execute when:

* System.exit()
* JVM crash
* Power failure

---

# throw Keyword

Used to explicitly throw exception.

Example:

```java
throw new RuntimeException("Error");
```

Characteristics:

* Used inside method body
* Throws one exception object

---

# throws Keyword

Used to declare exception.

Example:

```java
public void readFile()
        throws IOException
```

Characteristics:

* Used in method signature
* Can declare multiple exceptions

---

# throw vs throws

throw

* Actually throws exception
* Method body
* Exception object

throws

* Declares exception
* Method signature
* Exception class

---

# Custom Exception

User-defined exception.

Checked:

```java
class InvalidAgeException
        extends Exception {
}
```

Unchecked:

```java
class InvalidAgeException
        extends RuntimeException {
}
```

Benefits:

* Business-specific error handling
* Better readability

---

# Exception Propagation

Exception travels upward through call stack.

Flow:

main()
|
method1()
|
method2()
|
method3()

Exception

↑
↑
↑

main()

---

# Multiple Catch

One try block can have multiple catch blocks.

Correct Order:

```java
catch (ArithmeticException e)

catch (RuntimeException e)

catch (Exception e)
```

Child exceptions first.

Parent exceptions last.

---

# Try-With-Resources

Introduced in Java 7.

Automatically closes resources.

Resource must implement:

```java
AutoCloseable
```

Example:

```java
try (BufferedReader reader =
        new BufferedReader(...)) {

}
```

Benefits:

* Prevents resource leaks
* Cleaner code
* Automatic cleanup

---

# Most Important Exception Classes

Checked

* IOException
* SQLException
* FileNotFoundException

Unchecked

* NullPointerException
* ArithmeticException
* NumberFormatException
* IllegalArgumentException
* ArrayIndexOutOfBoundsException

---

# Interview Revision

Throwable
|
+-- Error
|
+-- Exception
|
+-- Checked Exception
|
+-- RuntimeException

throw -> Throws Exception

throws -> Declares Exception

finally -> Cleanup Block

Try-With-Resources -> AutoCloseable
