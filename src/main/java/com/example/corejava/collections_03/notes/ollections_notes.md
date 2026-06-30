# Collections Notes

## Collection Hierarchy

Collection Framework:

Collection
├── List
│   ├── ArrayList
│   ├── LinkedList
│   ├── Vector
│   └── Stack
│
├── Set
│   ├── HashSet
│   ├── LinkedHashSet
│   └── TreeSet
│
└── Queue
├── PriorityQueue
└── Deque

Map (Separate Hierarchy)
├── HashMap
├── LinkedHashMap
├── TreeMap
├── Hashtable
└── ConcurrentHashMap

---

# ArrayList

Internal DS:

* Dynamic Array

Features:

* Maintains insertion order
* Allows duplicates
* Allows null
* Fast random access
* Not thread-safe

Complexity:

* add() -> O(1)
* get() -> O(1)
* remove() -> O(n)

Resize Formula:
newCapacity = oldCapacity + (oldCapacity / 2)

---

# LinkedList

Internal DS:

* Doubly Linked List

Features:

* Maintains insertion order
* Allows duplicates
* Allows null
* Fast insertion/deletion
* Slow random access

Complexity:

* add() -> O(1)
* get() -> O(n)
* remove() -> O(1)

---

# Vector

Internal DS:

* Dynamic Array

Features:

* Synchronized
* Thread-safe
* Legacy Class

Difference from ArrayList:

* Vector synchronized
* ArrayList not synchronized

---

# Stack

Principle:

* LIFO

Methods:

* push()
* pop()
* peek()

Modern Alternative:

* ArrayDeque

---

# Queue

Principle:

* FIFO

Methods:

* offer()
* poll()
* peek()

---

# Deque

Double Ended Queue

Methods:

* addFirst()
* addLast()
* removeFirst()
* removeLast()

Preferred Implementation:

* ArrayDeque

---

# PriorityQueue

Internal DS:

* Binary Heap

Default:

* Min Heap

Features:

* Does not maintain insertion order
* Highest priority element first
* Null not allowed

Complexity:

* offer() -> O(log n)
* poll() -> O(log n)
* peek() -> O(1)

---

# HashMap

Internal DS:

* Array
* LinkedList
* Red Black Tree (Java 8)

Features:

* Key-Value Pair
* One null key
* Multiple null values
* Not thread-safe

Default Capacity:
16

Default Load Factor:
0.75

Complexity:

* put() -> O(1)
* get() -> O(1)
* remove() -> O(1)

Collision:
Multiple keys map to same bucket.

Treeification:
Bucket size > 8
LinkedList → Red Black Tree

---

# ConcurrentHashMap

Features:

* Thread-safe
* No null key
* No null value

Java 8:

* CAS
* Bucket-level locking

Iterator:

* Fail-Safe
* Weakly Consistent

---

# LinkedHashMap

Internal DS:

* HashMap
* Doubly Linked List

Feature:

* Maintains insertion order

---

# TreeMap

Internal DS:

* Red Black Tree

Features:

* Sorted by Key
* Null key not allowed

Complexity:

* put() -> O(log n)
* get() -> O(log n)

---

# HashSet

Internal DS:

* HashMap

Features:

* Unique elements only
* One null allowed

Internally:

hashMap.put(element, PRESENT)

Duplicate Detection:

* hashCode()
* equals()

---

# LinkedHashSet

Internal DS:

* LinkedHashMap

Features:

* Unique elements
* Maintains insertion order

---

# TreeSet

Internal DS:

* TreeMap
* Red Black Tree

Features:

* Unique elements
* Sorted order
* Null not allowed

Complexity:

* add() -> O(log n)
* contains() -> O(log n)

---

# Iterator

Methods:

* hasNext()
* next()
* remove()

Features:

* Forward traversal only

---

# ListIterator

Methods:

* previous()
* hasPrevious()
* add()
* set()

Features:

* Forward traversal
* Backward traversal

---

# Fail-Fast

Examples:

* ArrayList
* HashMap
* HashSet

Exception:
ConcurrentModificationException

Uses:

* modCount
* expectedModCount

---

# Fail-Safe

Examples:

* ConcurrentHashMap
* CopyOnWriteArrayList

No ConcurrentModificationException

---

# Comparable

Package:
java.lang

Method:
compareTo()

Used For:
Natural sorting

Example:
Employee by ID

---

# Comparator

Package:
java.util

Method:
compare()

Used For:
Custom sorting

Example:
Employee by Name
Employee by Salary

---

# Collection vs Collections

Collection:

* Interface

Collections:

* Utility Class

Common Methods:

* sort()
* reverse()
* shuffle()
* max()
* min()
* binarySearch()

---

# Most Important Topics

1. HashMap Internals
2. ConcurrentHashMap
3. HashSet Internals
4. Fail-Fast vs Fail-Safe
5. Comparable vs Comparator
6. ArrayList Internals
7. TreeMap
8. PriorityQueue
9. LinkedHashMap
10. Iterator vs ListIterator
