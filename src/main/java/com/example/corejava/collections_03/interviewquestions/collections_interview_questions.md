# Collections Interview Questions & Answers

## ArrayList

Q1. Which data structure does ArrayList use internally?

Answer:
Dynamic Array (Object[]).

---

Q2. Why is ArrayList get() fast?

Answer:
Array indexing provides O(1) access.

---

Q3. Why is insertion in middle slow?

Answer:
Elements need shifting.

---

## LinkedList

Q4. Which data structure does LinkedList use internally?

Answer:
Doubly Linked List.

---

Q5. Why is LinkedList access slower than ArrayList?

Answer:
Traversal required from head/tail.

---

## HashMap

Q6. Which data structure does HashMap use internally?

Answer:
Array + LinkedList + Red Black Tree.

---

Q7. Default capacity of HashMap?

Answer:
16

---

Q8. Default load factor?

Answer:
0.75

---

Q9. What is collision?

Answer:
Multiple keys mapping to same bucket.

---

Q10. What is treeification?

Answer:
Bucket LinkedList converts to Red Black Tree when size exceeds 8.

---

Q11. Why equals() and hashCode() are important?

Answer:
Used for bucket identification and key comparison.

---

Q12. Why HashMap allows one null key?

Answer:
Null key always stored in bucket 0.

---

## ConcurrentHashMap

Q13. Why ConcurrentHashMap does not allow null?

Answer:
Avoids ambiguity during concurrent operations.

---

Q14. Difference between Hashtable and ConcurrentHashMap?

Answer:
Hashtable locks entire map.
ConcurrentHashMap uses bucket-level locking.

---

Q15. Is ConcurrentHashMap fail-fast?

Answer:
No.
Fail-safe / weakly consistent.

---

## HashSet

Q16. How does HashSet work internally?

Answer:
Uses HashMap internally.

hashMap.put(element, PRESENT)

---

Q17. Why duplicates not allowed?

Answer:
hashCode() and equals() validation.

---

## TreeMap

Q18. Which data structure does TreeMap use?

Answer:
Red Black Tree.

---

Q19. Is TreeMap sorted by key or value?

Answer:
Key.

---

Q20. Why TreeMap does not allow null key?

Answer:
Keys must be compared for sorting.

---

## TreeSet

Q21. Which data structure does TreeSet use?

Answer:
TreeMap.

---

Q22. Why TreeSet does not allow duplicates?

Answer:
Duplicate elements are rejected during comparison.

---

## Iterator

Q23. Difference between Iterator and ListIterator?

Answer:

Iterator:

* Forward only

ListIterator:

* Forward and Backward

---

Q24. Can Iterator add element?

Answer:
No.

---

Q25. Can ListIterator add element?

Answer:
Yes.

---

## Fail-Fast vs Fail-Safe

Q26. What is Fail-Fast Iterator?

Answer:
Throws ConcurrentModificationException on structural modification.

---

Q27. What is Fail-Safe Iterator?

Answer:
Works on snapshot/copy or weakly consistent view.

---

Q28. Which collections are fail-fast?

Answer:
ArrayList, HashMap, HashSet.

---

Q29. Which collections are fail-safe?

Answer:
ConcurrentHashMap, CopyOnWriteArrayList.

---

## Comparable vs Comparator

Q30. Difference between Comparable and Comparator?

Answer:

Comparable:

* compareTo()
* Natural sorting

Comparator:

* compare()
* Custom sorting

---

Q31. Which package contains Comparable?

Answer:
java.lang

---

Q32. Which package contains Comparator?

Answer:
java.util

---

Q33. Can a class have multiple Comparable implementations?

Answer:
No.

---

Q34. Can a class have multiple Comparators?

Answer:
Yes.

---

## Frequently Asked Interview Questions

1. HashMap Internals
2. ConcurrentHashMap Internals
3. HashSet Internals
4. Fail-Fast vs Fail-Safe
5. Comparable vs Comparator
6. ArrayList vs LinkedList
7. HashMap vs Hashtable
8. HashMap vs ConcurrentHashMap
9. TreeMap Internals
10. TreeSet Internals
11. equals() vs hashCode()
12. Collision Handling
13. Load Factor
14. Treeification
15. Why ConcurrentHashMap doesn't allow null
