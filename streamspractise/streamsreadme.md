# ☕ Java Streams — Complete Interview Study Guide

> 12 Levels from Fundamentals to Expert | Interview-Ready Code Snippets

---

## Table of Contents

- [Level 1 — Fundamentals](#-level-1-fundamentals)
- [Level 2 — FlatMap](#-level-2-flatmap)
- [Level 3 — Grouping & Partitioning](#-level-3-grouping--partitioning)
- [Level 4 — Collectors](#-level-4-collectors)
- [Level 5 — Optional + Min/Max](#-level-5-optional--minmax)
- [Level 6 — IntStream / Primitive Streams](#-level-6-intstream--primitive-streams)
- [Level 7 — Advanced Transformations](#-level-7-advanced-transformations)
- [Level 8 — Sorting](#-level-8-sorting)
- [Level 9 — Real Interview Problems](#-level-9-real-interview-problems)
- [Level 10 — Object-Based Problems](#-level-10-object-based-problems)
- [Level 11 — Edge Cases & Tricky Questions](#-level-11-edge-cases--tricky-questions)
- [Level 12 — Mini Challenges](#-level-12-mini-challenges)

---

## 🔥 Level 1 — Fundamentals

### 1. Basic Transformations

```java
List<String> names = List.of("alice", "bob", "charlie");

// Uppercase list
List<String> upper = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Square each number
List<Integer> nums = List.of(1, 2, 3, 4, 5);
List<Integer> squares = nums.stream()
    .map(n -> n * n)
    .collect(Collectors.toList());

// Filter even numbers
List<Integer> evens = nums.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());

// Count elements > 10
long count = nums.stream()
    .filter(n -> n > 10)
    .count();
```

---

### 2. List → Set / Set → List

```java
List<Integer> listWithDups = List.of(1, 2, 2, 3, 3, 4);

// List → Set (removes duplicates)
Set<Integer> set = listWithDups.stream()
    .collect(Collectors.toSet());

// Set → List
List<Integer> backToList = new ArrayList<>(set);

// Remove duplicates using streams only (preserves order)
List<Integer> distinct = listWithDups.stream()
    .distinct()
    .collect(Collectors.toList());
```

---

### 3. List → Map ⭐ (Very Important)

```java
List<String> words = List.of("apple", "banana", "cherry");

// word → length
Map<String, Integer> wordLength = words.stream()
    .collect(Collectors.toMap(
        w -> w,
        String::length
    ));

// num → square
List<Integer> nums = List.of(1, 2, 3, 4);
Map<Integer, Integer> numSquare = nums.stream()
    .collect(Collectors.toMap(
        n -> n,
        n -> n * n
    ));
```

> ⚠️ **Interview Twist: Duplicate Key Handling**
>
> `Collectors.toMap()` throws `IllegalStateException` on duplicate keys.
> Fix with a **merge function**:

```java
List<String> wordsWithDups = List.of("apple", "ant", "banana", "apple");

Map<String, Integer> safeMap = wordsWithDups.stream()
    .collect(Collectors.toMap(
        w -> w,
        String::length,
        (oldVal, newVal) -> oldVal  // keep old on duplicate
    ));
```

---

## 🔥 Level 2 — FlatMap

### 4. Flatten Nested Collections

```java
List<List<String>> nested = List.of(
    List.of("a", "b", "c"),
    List.of("d", "e"),
    List.of("f", "g", "h", "i")
);

// Flatten list of lists
List<String> flat = nested.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.toList());

// Count total elements
long total = nested.stream()
    .flatMap(Collection::stream)
    .count();

// Find longest string
Optional<String> longest = nested.stream()
    .flatMap(Collection::stream)
    .max(Comparator.comparingInt(String::length));
```

---

### 5. Real Interview Pattern — Characters

```java
List<String> words = List.of("hello", "world", "java");

// All unique characters from list of words
Set<Character> uniqueChars = words.stream()
    .flatMap(w -> w.chars().mapToObj(c -> (char) c))
    .collect(Collectors.toSet());

// Character frequency
Map<Character, Long> charFreq = words.stream()
    .flatMap(w -> w.chars().mapToObj(c -> (char) c))
    .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
```

---

## 🔥 Level 3 — Grouping & Partitioning

### 6. groupingBy

```java
List<String> words = List.of("hi", "hello", "hey", "world", "java", "is");

// Group by length
Map<Integer, List<String>> byLength = words.stream()
    .collect(Collectors.groupingBy(String::length));

// Group numbers by even/odd
List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
Map<String, List<Integer>> evenOdd = nums.stream()
    .collect(Collectors.groupingBy(n -> n % 2 == 0 ? "EVEN" : "ODD"));

// Group employees by department
Map<String, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));
```

---

### 7. Counting Inside Grouping

```java
List<String> words = List.of("apple", "ant", "banana", "avocado", "berry");

// Word frequency (count occurrences)
Map<String, Long> wordFreq = words.stream()
    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

// Count words per length
Map<Integer, Long> countByLength = words.stream()
    .collect(Collectors.groupingBy(String::length, Collectors.counting()));
```

---

### 8. partitioningBy

```java
List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8);

// Split into even/odd
Map<Boolean, List<Integer>> partitioned = nums.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
// partitioned.get(true)  → even numbers
// partitioned.get(false) → odd numbers

// Split employees by salary
Map<Boolean, List<Employee>> bySalary = employees.stream()
    .collect(Collectors.partitioningBy(e -> e.getSalary() > 50000));
```

---

## 🔥 Level 4 — Collectors

### 9. Collectors.joining

```java
List<String> words = List.of("Java", "Streams", "Are", "Awesome");

// Simple join
String joined = words.stream()
    .collect(Collectors.joining(", "));
// Output: "Java, Streams, Are, Awesome"

// With prefix and suffix
String withBrackets = words.stream()
    .collect(Collectors.joining(", ", "[", "]"));
// Output: "[Java, Streams, Are, Awesome]"
```

---

### 10. Collectors.mapping

```java
// Extract only names from grouped employees
Map<String, List<String>> namesByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.mapping(Employee::getName, Collectors.toList())
    ));
```

---

### 11. Collectors.collectingAndThen ⭐ (Interview Favorite)

```java
// Get first element after collecting
String first = words.stream()
    .collect(Collectors.collectingAndThen(
        Collectors.toList(),
        list -> list.get(0)
    ));

// Get max salary and unwrap Optional
Integer maxSalary = employees.stream()
    .collect(Collectors.collectingAndThen(
        Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)),
        opt -> opt.map(Employee::getSalary).orElse(0)
    ));

// Collect to unmodifiable list
List<String> unmodifiable = words.stream()
    .collect(Collectors.collectingAndThen(
        Collectors.toList(),
        Collections::unmodifiableList
    ));
```

---

## 🔥 Level 5 — Optional + Min/Max

### 12. Find Min / Max

```java
List<Integer> nums = List.of(3, 1, 4, 1, 5, 9, 2, 6);

// Max number
Optional<Integer> max = nums.stream().max(Integer::compareTo);
max.ifPresent(System.out::println);

// Min number
Optional<Integer> min = nums.stream().min(Integer::compareTo);

// Longest string
Optional<String> longest = words.stream()
    .max(Comparator.comparingInt(String::length));

// Employee with highest salary
Optional<Employee> richest = employees.stream()
    .max(Comparator.comparingInt(Employee::getSalary));

// Safe unwrapping
int salary = richest.map(Employee::getSalary).orElse(0);
String name = richest.map(Employee::getName).orElseThrow(() ->
    new RuntimeException("No employees found"));
```

---

## 🔥 Level 6 — IntStream / Primitive Streams

### 13. IntStream Basics

```java
// Sum
int sum = IntStream.rangeClosed(1, 10).sum();  // 1+2+...+10 = 55

// Average
OptionalDouble avg = IntStream.range(1, 6).average();  // 1..5

// range vs rangeClosed
IntStream.range(1, 5)       // → 1, 2, 3, 4      (excludes end)
IntStream.rangeClosed(1, 5) // → 1, 2, 3, 4, 5   (includes end)

// Sum of list
int total = List.of(1, 2, 3, 4, 5).stream()
    .mapToInt(Integer::intValue)
    .sum();
```

---

### 14. boxed() — IntStream → Stream\<Integer\>

```java
List<Integer> list = IntStream.rangeClosed(1, 5)
    .boxed()  // IntStream → Stream<Integer>
    .collect(Collectors.toList());
```

---

### 15. Generate Sequences

```java
// Fibonacci using iterate (Java 9+)
Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
    .limit(10)
    .map(f -> f[0])
    .forEach(System.out::println);

// Infinite stream — first 10 even numbers
Stream.iterate(0, n -> n + 2)
    .limit(10)
    .collect(Collectors.toList());

// Generate random numbers
Stream.generate(Math::random)
    .limit(5)
    .forEach(System.out::println);
```

---

## 🔥 Level 7 — Advanced Transformations

### 16. Map vs FlatMap — Tricky Case

```java
List<String> words = List.of("Hello", "World");

// map → gives Stream<Stream<Character>>  ❌ wrong approach
// flatMap → gives Stream<Character>      ✅ correct

List<Character> chars = words.stream()
    .flatMap(w -> w.chars().mapToObj(c -> (char) c))
    .collect(Collectors.toList());
```

---

### 17. Reduce ⭐ (Critical)

```java
List<Integer> nums = List.of(1, 2, 3, 4, 5);

// Sum
int sum = nums.stream().reduce(0, Integer::sum);

// Product
int product = nums.stream().reduce(1, (a, b) -> a * b);

// Max
Optional<Integer> max = nums.stream().reduce(Integer::max);

// Concat strings manually
List<String> words = List.of("Java", "Streams", "Rocks");
String result = words.stream().reduce("", (a, b) -> a + " " + b).trim();
```

---

### 18. Custom Aggregation

```java
// Second highest number
Optional<Integer> secondHighest = nums.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .findFirst();
```

---

## 🔥 Level 8 — Sorting

### 19. Sorting Basics

```java
List<Integer> nums = List.of(5, 3, 1, 4, 2);

// Natural order
List<Integer> sorted = nums.stream()
    .sorted()
    .collect(Collectors.toList());

// Reverse order
List<Integer> reversed = nums.stream()
    .sorted(Comparator.reverseOrder())
    .collect(Collectors.toList());

// Sort strings
List<String> words = List.of("banana", "apple", "cherry");
List<String> sortedWords = words.stream()
    .sorted()
    .collect(Collectors.toList());
```

---

### 20. Custom Sorting

```java
// Sort strings by length
List<String> byLength = words.stream()
    .sorted(Comparator.comparingInt(String::length))
    .collect(Collectors.toList());

// Sort employees by salary
List<Employee> bySalary = employees.stream()
    .sorted(Comparator.comparingInt(Employee::getSalary))
    .collect(Collectors.toList());

// Multi-level sorting — by dept, then salary desc
List<Employee> multiSort = employees.stream()
    .sorted(Comparator.comparing(Employee::getDepartment)
        .thenComparing(Comparator.comparingInt(Employee::getSalary).reversed()))
    .collect(Collectors.toList());
```

---

## 🔥 Level 9 — Real Interview Problems

### 21. Word Problems

```java
List<String> words = List.of("apple", "rhythm", "hello", "fly", "stream");

// Count vowels in each word
Map<String, Long> vowelCount = words.stream()
    .collect(Collectors.toMap(
        w -> w,
        w -> w.chars().filter("aeiou"::indexOf).count() // simplified
    ));

// Words without vowels
List<String> noVowels = words.stream()
    .filter(w -> !w.matches(".*[aeiouAEIOU].*"))
    .collect(Collectors.toList());

// Find duplicate words
List<String> sentence = List.of("the", "quick", "the", "brown", "fox", "quick");
Set<String> duplicates = sentence.stream()
    .filter(w -> Collections.frequency(sentence, w) > 1)
    .collect(Collectors.toSet());
```

---

### 22. Frequency Problems

```java
String str = "programming";

// Character frequency from a string
Map<Character, Long> charFreq = str.chars()
    .mapToObj(c -> (char) c)
    .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

// Word frequency
List<String> words = List.of("apple", "banana", "apple", "cherry", "banana", "apple");
Map<String, Long> wordFreq = words.stream()
    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

// Most frequent element
String mostFrequent = wordFreq.entrySet().stream()
    .max(Map.Entry.comparingByValue())
    .map(Map.Entry::getKey)
    .orElseThrow();
```

---

### 23. Complex Transformation

```java
// List<List<String>> → Map<String, Long> (frequency across nested lists)
List<List<String>> nested = List.of(
    List.of("apple", "banana", "apple"),
    List.of("cherry", "banana"),
    List.of("apple", "cherry", "grape")
);

Map<String, Long> freq = nested.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
```

---

### 24. Distinct + Sorted + Limited

```java
List<Integer> nums = List.of(5, 3, 9, 1, 5, 7, 3, 8, 9);

// Top 3 highest numbers
List<Integer> top3 = nums.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .limit(3)
    .collect(Collectors.toList());

// Unique sorted elements
List<Integer> uniqueSorted = nums.stream()
    .distinct()
    .sorted()
    .collect(Collectors.toList());
```

---

## 🔥 Level 10 — Object-Based Problems

### Setup

```java
class Employee {
    private String name;
    private int salary;
    private String department;

    // constructor, getters, setters
    public Employee(String name, int salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }
    public String getName()       { return name; }
    public int getSalary()        { return salary; }
    public String getDepartment() { return department; }
}

List<Employee> employees = List.of(
    new Employee("Alice", 75000, "Engineering"),
    new Employee("Bob",   50000, "Marketing"),
    new Employee("Carol", 90000, "Engineering"),
    new Employee("Dave",  45000, "HR"),
    new Employee("Eve",   60000, "Marketing")
);
```

---

### Problems

```java
// Highest salary employee
Optional<Employee> highest = employees.stream()
    .max(Comparator.comparingInt(Employee::getSalary));

// Group by department
Map<String, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));

// Average salary per department
Map<String, Double> avgSalary = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingInt(Employee::getSalary)
    ));

// Employees with salary > 60000
List<Employee> highEarners = employees.stream()
    .filter(e -> e.getSalary() > 60000)
    .collect(Collectors.toList());

// Sort by salary (ascending)
List<Employee> sorted = employees.stream()
    .sorted(Comparator.comparingInt(Employee::getSalary))
    .collect(Collectors.toList());

// Get names of all employees
List<String> names = employees.stream()
    .map(Employee::getName)
    .collect(Collectors.toList());

// Department with highest average salary
String topDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingInt(Employee::getSalary)
    ))
    .entrySet().stream()
    .max(Map.Entry.comparingByValue())
    .map(Map.Entry::getKey)
    .orElseThrow();
```

---

## 🔥 Level 11 — Edge Cases & Tricky Questions

### Q: What happens when a stream is reused?

```java
Stream<String> stream = List.of("a", "b").stream();
stream.forEach(System.out::println);
stream.forEach(System.out::println); // ❌ throws IllegalStateException
// A stream can only be consumed ONCE
```

---

### Q: map() vs flatMap()

| | `map()` | `flatMap()` |
|---|---|---|
| Input | `T` | `T` |
| Output | `Stream<R>` (one-to-one) | `Stream<R>` (one-to-many, flattened) |
| Use case | Transform each element | Flatten nested structures |

```java
// map → Stream<Stream<Character>>
words.stream().map(w -> w.chars())          // ❌ nested streams

// flatMap → Stream<Character>
words.stream().flatMap(w -> w.chars()
    .mapToObj(c -> (char) c))               // ✅ flat
```

---

### Q: findFirst() vs findAny()

| | `findFirst()` | `findAny()` |
|---|---|---|
| Sequential | Returns first element | Returns first element |
| Parallel | Returns first in encounter order | Returns **any** element (faster) |
| Use case | When order matters | When order doesn't matter |

---

### Q: Parallel Stream Issues

```java
// ⚠️ Avoid shared mutable state with parallel streams
List<Integer> result = new ArrayList<>();
nums.parallelStream()
    .filter(n -> n > 2)
    .forEach(result::add); // ❌ NOT thread-safe

// ✅ Correct approach
List<Integer> result = nums.parallelStream()
    .filter(n -> n > 2)
    .collect(Collectors.toList()); // thread-safe collector
```

---

### Q: Stateful vs Stateless Operations

| Stateless | Stateful |
|---|---|
| `filter()` | `distinct()` |
| `map()` | `sorted()` |
| `flatMap()` | `limit()` |
| `peek()` | `skip()` |

- **Stateless**: Process each element independently — safe for parallel
- **Stateful**: Need to see other elements to process — can hurt parallel performance

---

## 🔥 Level 12 — Mini Challenges

### 1. Flatten → Filter → Group → Count

```java
List<List<String>> nested = List.of(
    List.of("apple", "ant", "avocado"),
    List.of("banana", "blueberry", "ant"),
    List.of("cherry", "apple")
);

Map<String, Long> result = nested.stream()
    .flatMap(Collection::stream)
    .filter(w -> w.startsWith("a"))    // filter step
    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
```

---

### 2. Second Highest Without Sorting

```java
// Using reduce — O(n), no sorting
int[] secondMax = {Integer.MIN_VALUE, Integer.MIN_VALUE}; // [max, secondMax]
nums.stream().forEach(n -> {
    if (n > secondMax[0]) { secondMax[1] = secondMax[0]; secondMax[0] = n; }
    else if (n > secondMax[1] && n != secondMax[0]) { secondMax[1] = n; }
});

// Or using streams cleanly
Optional<Integer> secondHighest = nums.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .findFirst();
```

---

### 3. Group by First Character

```java
// List<String> → Map<Character, List<String>>
List<String> words = List.of("apple", "avocado", "banana", "blueberry", "cherry");

Map<Character, List<String>> byFirstChar = words.stream()
    .collect(Collectors.groupingBy(w -> w.charAt(0)));
```

---

### 4. Longest Word in Nested List

```java
List<List<String>> nested = List.of(
    List.of("hi", "hello", "hey"),
    List.of("java", "streams"),
    List.of("programming", "code")
);

Optional<String> longest = nested.stream()
    .flatMap(Collection::stream)
    .max(Comparator.comparingInt(String::length));
```

---

### 5. Duplicate Characters in a String

```java
String s = "programming";

Set<Character> duplicates = s.chars()
    .mapToObj(c -> (char) c)
    .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
    .entrySet().stream()
    .filter(e -> e.getValue() > 1)
    .map(Map.Entry::getKey)
    .collect(Collectors.toSet());
// Output: {r, g, m}
```

---

## 📌 Quick Reference Card

| Operation | Method | Returns |
|---|---|---|
| Transform | `map()` | `Stream<R>` |
| Flatten | `flatMap()` | `Stream<R>` |
| Filter | `filter()` | `Stream<T>` |
| Sort | `sorted()` | `Stream<T>` |
| Remove dups | `distinct()` | `Stream<T>` |
| Limit | `limit(n)` | `Stream<T>` |
| Skip | `skip(n)` | `Stream<T>` |
| Count | `count()` | `long` |
| Match all | `allMatch()` | `boolean` |
| Match any | `anyMatch()` | `boolean` |
| Find | `findFirst()` | `Optional<T>` |
| Reduce | `reduce()` | `Optional<T>` |
| To list | `collect(toList())` | `List<T>` |
| To map | `collect(toMap())` | `Map<K,V>` |
| Group | `collect(groupingBy())` | `Map<K, List<T>>` |
| Partition | `collect(partitioningBy())` | `Map<Boolean, List<T>>` |
| Join | `collect(joining())` | `String` |

---

*Good luck with your interviews! 🚀*
