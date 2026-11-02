# Java Variables — A Practical Guide

## 1. Data Types

Java is a **statically typed** language — every variable must be declared with a type before it's used, and that type never changes.

### Primitive Types (8 total)

| Type      | Size   | Range / Notes                              | Example                |
| --------- | ------ | ------------------------------------------ | ---------------------- |
| `byte`    | 8-bit  | -128 to 127                                | `byte b = 100;`        |
| `short`   | 16-bit | -32,768 to 32,767                          | `short s = 5000;`      |
| `int`     | 32-bit | ~-2.1B to 2.1B (default for whole numbers) | `int x = 42;`          |
| `long`    | 64-bit | Very large integers; needs `L` suffix      | `long l = 123456789L;` |
| `float`   | 32-bit | Decimal numbers; needs `f` suffix          | `float f = 3.14f;`     |
| `double`  | 64-bit | Decimal numbers (default for decimals)     | `double d = 3.14159;`  |
| `char`    | 16-bit | Single character, in single quotes         | `char c = 'A';`        |
| `boolean` | 1-bit  | `true` or `false` only                     | `boolean flag = true;` |

### Reference Types

Everything that isn't a primitive is a **reference type** — it holds a reference (pointer) to an object in memory, not the value itself.

```java
String name = "Yousef";      // String is a class, not a primitive
int[] numbers = {1, 2, 3};   // Arrays
ArrayList<String> list = new ArrayList<>();
```

**Key distinction:** primitives store actual values directly; reference types store the memory address of an object.

---

## 2. Naming Variables

Java has both **rules** (compiler-enforced) and **conventions** (community standards).

### Rules (must follow, or code won't compile)

- Must start with a letter, `$`, or `_` (letters are standard practice).
- Cannot start with a digit.
- Can contain letters, digits, `$`, `_` after the first character.
- Cannot be a reserved keyword (`class`, `int`, `public`, `return`, etc.).
- Case-sensitive: `age` and `Age` are different variables.

### Conventions (not enforced, but expected)

- **camelCase** for variables and methods: `firstName`, `totalScore`, `isValid`.
- Names should be descriptive, not abbreviated cryptically: `userCount` not `uc`.
- Avoid single-letter names except for loop counters (`i`, `j`, `k`).

```java
int age = 25;          // good
int Age = 25;           // legal, but violates convention
int 2ndPlace = 5;       // illegal — starts with a digit
int class = 3;          // illegal — reserved keyword
```

---

## 3. Variable Syntax

The general form for declaring a variable:

```
<type> <variableName> = <value>;
```

### Declaration only (no initial value)

```java
int score;
```

### Declaration + initialization

```java
int score = 100;
```

### Multiple variables of the same type

```java
int x = 1, y = 2, z = 3;
```

### Assigning later

```java
int score;      // declared
score = 100;     // assigned later
```

<!-- ### Type inference with `var` (Java 10+)
Java can infer the type from the assigned value — but it's still statically typed under the hood; `var` is just a shorthand at compile time.

```java
var count = 10;          // inferred as int
var message = "Hello";   // inferred as String
``` -->

---

## 4. Constants vs. Variables

| Aspect            | Variable                           | Constant                              |
| ----------------- | ---------------------------------- | ------------------------------------- |
| Value             | Can change after assignment        | Cannot change once assigned           |
| Keyword           | none needed (just the type)        | `final`                               |
| Naming convention | camelCase                          | UPPER_SNAKE_CASE                      |
| Typical use       | Data that changes during execution | Fixed values (config, math constants) |

Attempting to reassign a `final` variable causes a **compile-time error**, which is exactly the point — it protects the value from accidental changes.

---

## 5. Constants Syntax

Use the `final` keyword before the type:

```
final <type> <CONSTANT_NAME> = <value>;
```

### Examples

```java
final double PI = 3.14159;
final int MAX_USERS = 100;
final String APP_NAME = "MyApp";
```

### Class-level constant (commonly combined with `static`)

When a constant belongs to the class itself rather than any one object, it's typically declared `static final`:

```java
public class VariableDemo {
     // Constants — class-level, shared, immutable
    static final double TAX_RATE = 0.14;

    public static void main(String[] args) {
        // you can access TAX_RATE here
    }
    // also you can access TAX_RATE here
}
```

- `static` → one shared copy, belongs to the class (not each instance).
- `final` → value can never be reassigned.

### Attempting to reassign (this will NOT compile)

```java
final int MAX_USERS = 100;
MAX_USERS = 200; // Compile error: cannot assign a value to final variable
```

---

## Quick Reference Summary

```java
public class VariableDemo {
    // Constants — class-level, shared, immutable
    static final double TAX_RATE = 0.14;

    public static void main(String[] args) {
        // Primitive variables
        int age = 25;
        double price = 19.99;
        boolean isAvailable = true;
        char grade = 'A';

        // Reference variable
        String productName = "Keyboard";

        // Local constant (block-scoped)
        final int MAX_ITEMS = 10;

        System.out.println(productName + " costs $" + price);
    }
}
```
