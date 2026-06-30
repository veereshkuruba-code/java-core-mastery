# Strings Interview Questions

# String Basics

Q1. Why String is immutable?

Q2. Why String class is final?

Q3. What are advantages of String immutability?

Q4. Why String used as HashMap key?

------------------------------------------------------------

# String Pool

Q5. What is String Constant Pool?

Q6. Where are String literals stored?

Q7. Where are strings created using
new keyword stored?

Q8. How many objects created?

String s1 = "Java";
String s2 = "Java";

Answer:
One object in SCP.

------------------------------------------------------------

Q9. How many objects created?

String s1 = new String("Java");

Answer:
Two objects may be created:
- one in SCP
- one in Heap

------------------------------------------------------------

Q10. What does intern() method do?

------------------------------------------------------------

# == vs equals()

Q11. Difference between == and equals()?

Q12. What does == compare?

Q13. What does equals() compare?

Q14. Why s1 == s2 becomes true
for String literals?

------------------------------------------------------------

# StringBuilder vs StringBuffer

Q15. Difference between
StringBuilder and StringBuffer?

Q16. Which is thread-safe?

Q17. Which is faster?

Q18. Why StringBuffer slower?

------------------------------------------------------------

# String Methods

Q19. Difference between
equals() and equalsIgnoreCase()?

Q20. Which method used for substring?

Q21. Which method used to remove spaces?

Q22. Does String method modify
original object?

------------------------------------------------------------

# substring()

Q23. Is beginIndex inclusive?

Q24. Is endIndex inclusive?

Q25. What is complexity of substring()?

------------------------------------------------------------

# String Internals

Q26. How String stores data internally?

Q27. What happens internally when:

String s = "Java";

Q28. Difference between SCP and Heap?

Q29. How JVM optimizes String memory?

------------------------------------------------------------

# Scenario-Based Questions

Q30. Output?

String s1 = "Java";
String s2 = new String("Java");

System.out.println(s1 == s2);

------------------------------------------------------------

Q31. Output?

String s1 = "Java";
String s2 = "Java";

System.out.println(s1 == s2);

------------------------------------------------------------

Q32. Output?

String s = "Java";

s.concat(" Programming");

System.out.println(s);

------------------------------------------------------------

# MOST IMPORTANT QUESTIONS

1. String Pool
2. String Immutability
3. == vs equals()
4. intern() method
5. StringBuilder vs StringBuffer
6. String memory management
7. substring() internals
8. Why String immutable?
9. Why String final?
10. Why String used in HashMap?