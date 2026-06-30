# Strings Notes

# 1. String

- String is immutable.
- String class is final.
- Stored inside String Constant Pool (SCP).

Advantages:
- Security
- Thread safety
- Memory optimization
- HashMap key reliability

------------------------------------------------------------

# 2. String Constant Pool (SCP)

- Special memory area inside Heap.
- Stores String literals.
- JVM reuses existing literals.

Example:

String s1 = "Java";
String s2 = "Java";

Only one object created in SCP.

------------------------------------------------------------

# 3. String Immutability

- String object cannot be modified.
- Modification creates new object.

Example:

String str = "Java";

str = str + " Programming";

New object:
"Java Programming"

------------------------------------------------------------

# 4. == vs equals()

== :
- Reference comparison
- Checks memory address

equals() :
- Content comparison

Example:

String s1 = "Java";
String s2 = new String("Java");

s1 == s2 -> false
s1.equals(s2) -> true

------------------------------------------------------------

# 5. StringBuilder

- Mutable
- Fast
- Not thread-safe

Used in:
- Single-threaded applications

------------------------------------------------------------

# 6. StringBuffer

- Mutable
- Thread-safe
- Slower than StringBuilder

Used in:
- Multi-threaded applications

------------------------------------------------------------

# 7. StringBuilder vs StringBuffer

StringBuilder:
- Faster
- No synchronization

StringBuffer:
- Synchronized
- Thread-safe

------------------------------------------------------------

# 8. String Memory Management

String Literal:
- Stored in SCP

new String():
- Creates Heap object

Example:

String s1 = "Java";
String s2 = new String("Java");

Two objects may exist.

------------------------------------------------------------

# 9. intern() Method

- Returns SCP reference.
- Adds string into pool if absent.

Example:

String s = new String("Java");

s.intern();

------------------------------------------------------------

# 10. String Methods

Important Methods:

- length()
- charAt()
- substring()
- contains()
- replace()
- trim()
- equals()
- toUpperCase()
- toLowerCase()

------------------------------------------------------------

# 11. substring()

substring(beginIndex, endIndex)

- beginIndex inclusive
- endIndex exclusive

Example:

"Java".substring(0,2)

Output:
Ja

------------------------------------------------------------

# 12. StringJoiner

- Introduced in Java 8
- Used to join strings efficiently

Supports:
- delimiter
- prefix
- suffix

------------------------------------------------------------

# 13. StringTokenizer

- Splits string into tokens
- Legacy class
- Modern alternative:
  split()

------------------------------------------------------------

# 14. String Formatting

Methods:
- String.format()
- printf()

Format Specifiers:
%s -> String
%d -> Integer
%f -> Float/Double

------------------------------------------------------------

# 15. Most Asked Interview Topics

1. String Pool
2. String Immutability
3. == vs equals()
4. StringBuilder vs StringBuffer
5. intern() method
6. String memory management
7. substring() internals
8. Why String is final?
9. Why String immutable?
10. Why String used as HashMap key?