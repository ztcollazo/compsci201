# Java

- Object-oriented
- Strongly and statically typed
- `.java` source code → compiled to `.class` bytecode → executed by JVM
- Case-sensitive

## Static/Strong Typing

- Every variable has a type known at **compile time**
- Type errors usually caught at compile time
- Python is dynamically typed; types determined at runtime
- Types can be **primitive** or **reference types**
- Primitives: `int`, `double`, `char`, `boolean`, `long`, `byte`, `short`, `float`
- Reference types: objects, arrays, `String`, etc.
- Reference variables hold a **reference to an object**, not the object itself
- `double` vs `Double`, `int` vs `Integer`, etc.

## Variables

- Variable = type + name + value
- `=` is **assignment**, not equality
- `==` tests equality (primitive values or object references)
- Local variables must be initialized before use

```java
String x = "hello"; // type String, name x, value "hello"
int n = 5;
final int MAX = 10; // cannot be reassigned
```

## Classes & Objects

- Class: blueprint combining **state** (fields) and **behavior** (methods)
- Object: **instance** of a class
- Field/instance variable: stores an object's state
- Method: behavior belonging to a class
- Constructor: initializes a new object; same name as class, no return type
- `new` creates/instantiates an object

```java
Scanner scanner = new Scanner(new File("file.txt"));
scanner.next();
```

- Two variables can reference the **same object**
- `a == b` on objects asks "same object/reference?"
- `a.equals(b)` usually asks "same contents/value?"
- Public class normally stored in a file with the same name: `Thing.java`

### Access / Modifiers

- `public`: accessible everywhere
- `private`: accessible only inside class
- `protected`: class/package/subclasses
- No modifier: package-private
- `static`: belongs to the **class**, not individual objects
    - `Math.max(...)`, `ClassName.method()`
- `final`: cannot be reassigned/overridden depending on context

## Inheritance & Interfaces

- `extends`: class inherits from another class
- Subclass **is-a** superclass
- Can override inherited methods
- `super` refers to superclass / constructor
- Java classes can extend only **one class**

```java
class Dog extends Animal {
    @Override
    public void speak() { ... }
}
```

- `interface`: defines behavior a class promises to implement
- `implements`: class implements an interface
- Can implement multiple interfaces
- Examples: `List`, `Set`, `Comparable`

## Polymorphism

- Variable can have a general type while referencing a more specific object

```java
List<String> words = new ArrayList<>();
Animal a = new Dog();
```

- Which overridden method runs depends on the actual object
- Prefer declaring variables using the **interface** when possible

## Wrapper Classes

- Object versions of primitives
- `Integer` ↔ `int`, `Double` ↔ `double`, etc.
- Needed for generics/collections: `ArrayList<Integer>`, not `ArrayList<int>`
- **Autoboxing/unboxing** automatically converts between primitive and wrapper

## Generics

- `<Type>` specifies what type a class/collection contains
- Gives compile-time type safety

```java
List<String> names = new ArrayList<>();
Map<String, Integer> counts = new HashMap<>();
```

## Operators

- Arithmetic: `+`, `-`, `*`, `/`, `%`
- Comparison: `==`, `!=`, `>`, `<`, `>=`, `<=`
- Boolean: `!`, `&&`, `||`
- Increment/decrement: `++`, `--`
- Integer division truncates: `5 / 2 == 2`
- Cast if necessary: `(double) 5 / 2 == 2.5`

## Booleans / Conditionals

- `true` / `false`
- `&&` = AND, `||` = OR, `!` = NOT
- **Short-circuit evaluation**
    - `A && B`: skip B if A is false
    - `A || B`: skip B if A is true

```java
if (5 < 7 && 3 > 2) {
    System.out.println("hello");
} else {
    System.out.println("no");
}
```

## Strings

- `String` is an object/reference type, not primitive
- Strings are **immutable**; modifying one creates a new `String`
- Indexing starts at **0**
- `.length()` for length
- `.charAt(i)` instead of `[i]`
- `.substring(...)`, `.indexOf(...)`, `.contains(...)`
- Use `.equals()` for contents, **not `==`**

```java
s.equals("hello");
s.charAt(0);
```

- Repeated string concatenation can be slow → use `StringBuilder` when doing lots of changes

## Arrays

- Fixed length at creation
- Can contain primitives or objects
- Indexing starts at 0
- `.length` is a **field**, not method
- Default values: `0`, `false`, `null`, etc.
- `Arrays.fill`, `Arrays.sort`, etc.

```java
int[] nums = new int[10];
int[] nums2 = {1, 2, 3};

nums[0] = 5;
System.out.println(nums.length);
```

## Collections

- `Collection` is an **interface**
- Main subinterfaces: `List`, `Set`, `Queue`
- `Map` is separate (not a `Collection`)
- Common methods: `add`, `remove`, `contains`, `clear`, `size`, `addAll`
- Collections store objects, not primitives

## Lists

- Ordered collection
- Allows duplicates
- Indexed
- `List` is an **interface**
- Main implementations: `ArrayList`, `LinkedList`

```java
List<Integer> nums = new ArrayList<>();
```

- `List.of(...)` creates a convenient **immutable** list

## ArrayLists

- Dynamic/resizable array
- Fast O(1) index access
- O(1) amortized append
- O(n) insert/remove near front/middle
- O(n) `contains`
- Uses an array internally and grows when needed
- Methods: `add`, `get`, `set`, `remove`, `contains`, `size`

## LinkedLists

- Each element/node points to neighboring node(s)
- O(1) add/remove at ends
- O(n) indexed access
- Implements `List` and `Deque`
- Usually prefer `ArrayList` unless linked-list behavior is specifically useful

## Sets

- Store **unique** elements
- Cannot be indexed
- `HashSet`: O(1) average `add`/`contains`, no sorted order
- `TreeSet`: O(log n) `add`/`contains`, maintains sorted order
- Common: `add`, `remove`, `contains`

## Maps

- Store **key → value** pairs
- Keys are unique
- `put`, `get`, `remove`, `containsKey`, `getOrDefault`, `putIfAbsent`
- `HashMap`: O(1) average lookup/insertion, no sorted order
- `TreeMap`: O(log n), keys maintained in sorted order

```java
Map<String, Integer> counts = new HashMap<>();
counts.put("hello", 1);
counts.put("hello", counts.getOrDefault("hello", 0) + 1);
```

## Loops

```java
for (int k = 0; k < a.length; k++) {
    System.out.println(a[k]);
}

for (int v : a) { // for-each
    System.out.println(v);
}

while (condition) {
    // ...
}
```

- Traditional `for`: useful when index matters
- For-each: useful when you only need each element
- `break`: exit loop
- `continue`: skip to next iteration

## Hashing

- Every Java object has `.hashCode()` and `.equals()`
- Used by `HashMap` and `HashSet`
- If `a.equals(b)` → they **must have same hash code**
- Same hash code does **not** imply `.equals()`
- Hash collisions are allowed
- If overriding `equals`, generally override `hashCode` too
- Default `Object.equals` essentially checks object identity

## Abstract Data Types

- Defines **what operations do**, not how they're implemented
- Behavior/API from user's perspective
- One ADT can have multiple implementations
    - `List` → `ArrayList`, `LinkedList`
    - `Set` → `HashSet`, `TreeSet`
    - `Queue` → `LinkedList`, `ArrayDeque`

## Comparable & Comparators

- `Comparable<T>` defines an object's **natural ordering**
- Implement `.compareTo(...)`
- Negative → less than, 0 → equal ordering, positive → greater than
- Don't assume return value is exactly `-1` or `1`

```java
a.compareTo(b);
```

- `Comparator<T>` defines an **external/custom ordering**
- `Comparator.comparing(...)`
- `.thenComparing(...)`
- `Comparator.naturalOrder()`
- `Comparator.reverseOrder()`

```java
list.sort(comparator);
Collections.sort(list, comparator);
```

## Queues, Stacks & Deques

- Queue = FIFO
- Stack = LIFO
- `Queue` is an interface
- `Deque` supports operations at **both ends**
- `ArrayDeque` generally preferred for both queues and stacks
- `LinkedList` can also implement queue/deque behavior

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1);
stack.pop();

Queue<Integer> queue = new ArrayDeque<>();
queue.add(1);
queue.remove();
```

- `Stack` class exists but is older; generally prefer `ArrayDeque`

## PriorityQueue

- Queue ordered by **priority**, not insertion time
- Implemented using a heap
- Default is smallest element first
- `add`: O(log n)
- `remove`/`poll`: O(log n)
- `peek`: O(1)
- Can supply a `Comparator` for custom priority

## Exceptions

- Represent errors/exceptional conditions
- `try` / `catch` handles exceptions
- `throw` creates/throws an exception
- `throws` declares that a method may throw one
- Checked exceptions must be caught or declared

```java
try {
    // code
} catch (Exception e) {
    // handle error
}
```

## `null`

- Means a reference points to **no object**
- Calling a method/field on `null` → `NullPointerException`
- Primitives cannot be `null`

## APIs / Libraries

- API = available classes/methods and rules for using them
- Java standard library provides collections, I/O, math, etc.
- Import classes from packages:

```java
import java.util.ArrayList;
import java.util.*;
```
