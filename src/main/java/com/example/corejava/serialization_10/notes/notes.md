# Serialization Notes

## What is Serialization?

Serialization is the process of converting an object's state into a byte stream so that it can be:

* Stored in a file
* Sent over a network
* Cached
* Persisted for future use

```text
Object
   |
Serialization
   |
Byte Stream
   |
File / Network
```

---

## What is Deserialization?

Deserialization is the process of reconstructing an object from a byte stream.

```text
File / Network
      |
Byte Stream
      |
Deserialization
      |
Object
```

---

# Serializable Interface

Serializable is a marker interface.

```java
public interface Serializable {
}
```

Characteristics:

* Contains no methods
* Provides metadata to JVM
* Enables object serialization

---

# Marker Interface

A marker interface does not contain any methods.

Examples:

```java
Serializable
Cloneable
Remote
```

Purpose:

* Provide metadata to JVM
* Enable special behavior

---

# transient Keyword

Used to exclude a field from serialization.

```java
private transient String password;
```

Before Serialization:

```text
id=101
name=John
password=admin123
```

After Deserialization:

```text
id=101
name=John
password=null
```

Important:

* Sensitive fields can be skipped
* JVM assigns default values after deserialization

---

# serialVersionUID

Version identifier used during serialization and deserialization.

```java
private static final long serialVersionUID = 1L;
```

Purpose:

* Verify class compatibility
* Prevent InvalidClassException
* Maintain version control

Without explicit UID:

```text
JVM generates one automatically
```

Recommended:

```java
private static final long serialVersionUID = 1L;
```

---

# Static Variables and Serialization

Static variables are not serialized.

```java
private static String companyName;
```

Reason:

```text
Serialization stores object state.

Static fields belong to class state.
```

---

# Inheritance and Serialization

Case 1:

```java
Parent implements Serializable
Child implements Serializable
```

Result:

```text
Parent Fields  -> Serialized
Child Fields   -> Serialized
```

Case 2:

```java
Parent NOT Serializable
Child Serializable
```

Result:

```text
Parent Fields  -> Not Serialized
Child Fields   -> Serialized
```

Parent no-arg constructor executes during deserialization.

---

# Custom Serialization

Methods:

```java
private void writeObject(ObjectOutputStream out)

private void readObject(ObjectInputStream in)
```

Purpose:

* Encrypt data
* Decrypt data
* Customize serialization logic

JVM automatically invokes these methods.

---

# Externalizable

Provides complete control over serialization.

```java
implements Externalizable
```

Mandatory Methods:

```java
writeExternal()

readExternal()
```

Mandatory Constructor:

```java
public Employee() {
}
```

Developer controls:

* What gets serialized
* What gets deserialized

---

# Serializable vs Externalizable

| Feature                 | Serializable | Externalizable     |
| ----------------------- | ------------ | ------------------ |
| Control                 | JVM          | Developer          |
| Automatic Serialization | Yes          | No                 |
| Custom Logic            | Optional     | Mandatory          |
| Performance             | Good         | Potentially Faster |
| No-Arg Constructor      | Not Required | Required           |
| Complexity              | Easy         | Advanced           |

---

# Serialization Flow

```text
Object
   |
ObjectOutputStream
   |
Byte Stream
   |
File (.ser)
```

Deserialization:

```text
File (.ser)
   |
ObjectInputStream
   |
Object
```

---

# Common Exceptions

## NotSerializableException

Occurs when class does not implement Serializable.

```java
java.io.NotSerializableException
```

---

## InvalidClassException

Occurs when serialVersionUID mismatch happens.

```java
java.io.InvalidClassException
```

---

# Best Practices

1. Always define serialVersionUID.
2. Use transient for sensitive fields.
3. Prefer Serializable for most applications.
4. Use Externalizable only when full control is required.
5. Keep Serializable classes backward compatible.
6. Avoid serializing unnecessary data.
7. Document version changes carefully.
