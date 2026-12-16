# Strings in JAVA

## Strings are Immutable in Java

In Java, String is an immutable class. This means that once a String object is created, its value cannot be changed.

Whenever we perform an operation on a String, a new String object is created instead of modifying the existing object.

### Example 1: String Immutability

```java
public class Main {
    public static void main(String[] args) {
        String str = "Hello";

        str.concat(" World");

        System.out.println(str);
    }
}
```

### Output

```text
Hello
```

### Explanation

1. A String object `"Hello"` is created.
2. The `concat()` method produces a new String `"Hello World"`.
3. The new String is not assigned to any variable.
4. Therefore, the original String remains unchanged.

---

## Reassigning a String

```java
public class Main {
    public static void main(String[] args) {
        String str = "Hello";

        str = str.concat(" World");

        System.out.println(str);
    }
}
```

### Output

```text
Hello World
```

### Explanation

- The original String `"Hello"` remains unchanged.
- A new String `"Hello World"` is created.
- The variable `str` now references the new String object.

---

## Why Are Strings Immutable in Java?

### 1. Security

String immutability helps protect sensitive values from unexpected modification.

### 2. Thread Safety

Immutable Strings can be safely shared between multiple threads.

### 3. String Constant Pool

Java maintains a String Pool to reuse String literals and optimize memory usage.

### 4. HashMap Performance

Strings are commonly used as HashMap keys because their hash codes remain consistent.

---

## String vs StringBuilder vs StringBuffer

| Feature                       | String                 | StringBuilder            | StringBuffer             |
| ----------------------------- | ---------------------- | ------------------------ | ------------------------ |
| Mutable                       | No                     | Yes                      | Yes                      |
| Thread Safe                   | Yes                    | No                       | Yes                      |
| Performance for modifications | Slower                 | Faster                   | Synchronized             |
| Memory                        | New objects on changes | Modifies existing object | Modifies existing object |

---

## Important Interview Question

### Q: If Strings are immutable, how can we change their values?

```java
String str = "Java";
str = "Python";

System.out.println(str);
```

### Output

```text
Python
```

### Explanation

The String object `"Java"` is not modified.

Instead, the variable `str` starts referencing another String object, `"Python"`.

**Conclusion:** String objects are immutable, but String reference variables can be reassigned.# Strings in Java

## 1. Strings Are Immutable in Java

A `String` is **immutable**: after a `String` object is created, its characters cannot be changed. Operations such as `concat()` return a new string instead of editing the original.

```java
String str = "Hello";
str.concat(" World");
System.out.println(str); // Hello
```

**Why does it print `Hello`?**

1. `str` refers to the string `"Hello"`.
2. `concat(" World")` creates the result `"Hello World"`.
3. Because the result is not assigned, `str` still refers to `"Hello"`.

To use the new value, reassign the variable:

```java
String str = "Hello";
str = str.concat(" World");
System.out.println(str); // Hello World
```

The original `"Hello"` object has **not** changed. Only the reference stored in `str` has changed.

## 2. Can We Make a String Mutable?

**No.** Java's `String` class is always immutable. Instead, use **`StringBuilder`** or **`StringBuffer`** when you need to change a sequence of characters in place.

### Using StringBuilder

`StringBuilder` is mutable and is generally the best choice for repeated text changes when synchronization is unnecessary.

```java
public class Main {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println(sb); // Hello World
    }
}
```

**Step by step:**

1. `new StringBuilder("Hello")` creates a mutable character sequence.
2. `append(" World")` updates that same `StringBuilder` object.
3. Printing `sb` now shows `Hello World`. Unlike `String.concat()`, no reassignment is required.

**Prove that the same object is modified:**

```java
StringBuilder first = new StringBuilder("Java");
StringBuilder second = first;
first.append(" Programming");

System.out.println(first);          // Java Programming
System.out.println(second);         // Java Programming
System.out.println(first == second); // true
```

Both variables refer to the same `StringBuilder`. Its internal storage can grow as needed, but the `StringBuilder` object's identity stays the same.

### Using StringBuffer

`StringBuffer` is also mutable, but its methods are synchronized. It is useful when multiple threads share a mutable character sequence and need synchronized individual operations.

```java
StringBuffer sb = new StringBuffer("Hello");
sb.append(" Java");
System.out.println(sb); // Hello Java
```

**Note:** Synchronization of individual methods does not automatically make a sequence of multiple operations atomic.

## 3. Useful StringBuilder Methods

| Method        | Purpose              | Example                   |
| ------------- | -------------------- | ------------------------- |
| `append()`    | Add text at the end  | `sb.append(" World")`     |
| `insert()`    | Insert at an index   | `sb.insert(0, "Hi ")`     |
| `replace()`   | Replace a range      | `sb.replace(0, 5, "Hey")` |
| `delete()`    | Remove a range       | `sb.delete(0, 2)`         |
| `reverse()`   | Reverse the sequence | `sb.reverse()`            |
| `setCharAt()` | Change one character | `sb.setCharAt(0, 'h')`    |

Indexes are zero-based. For `replace(start, end, ...)` and `delete(start, end)`, the `start` index is inclusive and the `end` index is exclusive.

```java
StringBuilder sb = new StringBuilder("Hello Java");
sb.replace(6, 10, "Python");
System.out.println(sb); // Hello Python

sb.reverse();
System.out.println(sb); // nohtyP olleH
```

## 4. String vs StringBuilder vs StringBuffer

| Feature         | String                           | StringBuilder          | StringBuffer                                  |
| --------------- | -------------------------------- | ---------------------- | --------------------------------------------- |
| Mutable?        | No                               | Yes                    | Yes                                           |
| Synchronization | Not needed for immutable content | No                     | Methods synchronized                          |
| Repeated edits  | Produces new string values       | Usually efficient      | Efficient, with synchronization overhead      |
| Typical use     | Fixed text                       | Building/changing text | Shared mutable text requiring synchronization |

## 5. Why Is String Immutable?

- **Safe sharing:** Threads can read the same immutable string without worrying that another thread will change its contents.
- **String pool:** String literals can be reused safely.
- **Reliable keys:** A string's contents and hash code stay consistent when used as a `HashMap` key.
- **Security:** Values passed as strings cannot be modified through the same object reference.

## 6. Interview Questions

**Q1. If `String` is immutable, why does `str = "Python"` work?**  
The variable can point to a different object. The old string object is not modified.

**Q2. Is `StringBuilder` a mutable `String`?**  
No. It is a different class that stores a mutable character sequence.

**Q3. Which should I use for repeated concatenation in a loop?**  
Usually `StringBuilder`, because it avoids creating a new `String` value for each update.

**Q4. What is the main difference between `StringBuilder` and `StringBuffer`?**  
`StringBuffer` synchronizes its methods; `StringBuilder` does not.

**Q5. How do I convert a `StringBuilder` back to a `String`?**

```java
StringBuilder sb = new StringBuilder("Java");
String result = sb.toString();
System.out.println(result); // Java
```

`result` is an immutable `String`.

## Key Takeaway

- `String` = **immutable**.
- `StringBuilder` = **mutable**, usually preferred for repeated edits.
- `StringBuffer` = **mutable**, with synchronized methods.

> You cannot change an existing `String` object. Use `StringBuilder` or `StringBuffer` to work with mutable text.
