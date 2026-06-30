# Serialization Interview Questions

## Q1. What is Serialization?

Serialization is the process of converting an object's state into a byte stream for storage or transmission.

---

## Q2. What is Deserialization?

Deserialization is the process of reconstructing an object from a byte stream.

---

## Q3. What is Serializable?

Serializable is a marker interface that enables object serialization.

```java
public interface Serializable {
}
```

---

## Q4. Why is Serializable called a Marker Interface?

Because it contains no methods and only provides metadata to JVM.

---

## Q5. What happens if Serializable is not implemented?

JVM throws:

```java
java.io.NotSerializableException
```

---

## Q6. What is transient?

Used to exclude fields from serialization.

```java
private transient String password;
```

---

## Q7. Are transient fields restored after deserialization?

No.

Default values are assigned.

```java
int     -> 0
boolean -> false
Object  -> null
```

---

## Q8. What is serialVersionUID?

A version identifier used to verify class compatibility during deserialization.

---

## Q9. What happens when serialVersionUID mismatches?

JVM throws:

```java
java.io.InvalidClassException
```

---

## Q10. Is serialVersionUID mandatory?

No.

But it is strongly recommended.

---

## Q11. Are static variables serialized?

No.

Static variables belong to the class, not the object.

---

## Q12. Can Child be Serializable if Parent is not?

Yes.

Only child fields are serialized.

Parent fields are restored using parent constructor.

---

## Q13. What constructor executes during deserialization?

Normally constructors are skipped.

Exception:

```text
Non-Serializable Parent Constructor
```

executes during deserialization.

---

## Q14. What is Custom Serialization?

Custom serialization allows developers to control serialization using:

```java
writeObject()

readObject()
```

---

## Q15. Who invokes writeObject() and readObject()?

JVM invokes them automatically.

---

## Q16. Why use transient with Custom Serialization?

To prevent default serialization and manually control field persistence.

---

## Q17. What is Externalizable?

An interface providing complete control over serialization and deserialization.

---

## Q18. Which methods must be implemented in Externalizable?

```java
writeExternal()

readExternal()
```

---

## Q19. Why is a public no-arg constructor required in Externalizable?

JVM creates the object first and then calls readExternal().

---

## Q20. Difference Between Serializable and Externalizable?

| Serializable                   | Externalizable                     |
| ------------------------------ | ---------------------------------- |
| Automatic                      | Manual                             |
| Easy                           | Advanced                           |
| JVM Controlled                 | Developer Controlled               |
| No No-Arg Constructor Required | Public No-Arg Constructor Required |

---

## Q21. Which is preferred in real projects?

Usually:

```text
Serializable
```

because it is simpler and sufficient for most use cases.

Externalizable is used only when full control or optimization is required.

---

## Q22. Which Serialization Questions Are Frequently Asked?

Most Common:

1. What is Serialization?
2. What is Serializable?
3. Marker Interface?
4. transient Keyword?
5. serialVersionUID?
6. Static Variables Serialized?
7. Parent Not Serializable?
8. Custom Serialization?
9. Externalizable vs Serializable?
10. InvalidClassException?
