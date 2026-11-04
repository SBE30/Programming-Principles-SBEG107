# Java Enums: A Beginner's Guide

*No OOP knowledge needed. If you know variables, `if` statements, and `switch`, you are ready.*

---

## 1. The Problem Enums Solve

Imagine you are writing a program that stores a **level**: low, medium, or high.

You could use a `String`:

```java
String level = "MEDIUM";
```

But what if you make a typo?

```java
String level = "MEDUIM";   // typo, and Java does NOT complain!
```

Java accepts it, because any text is a valid `String`. The bug only shows up later, when your program behaves strangely.

You could use numbers instead (`1` = low, `2` = medium, `3` = high), but then `level = 7` is allowed too, and nobody remembers what `2` means.

**What we want:** a variable that can only hold one of a few allowed values that **we** choose, and Java should refuse anything else.

That is exactly what an **enum** is.

---

## 2. What Is an Enum?

An **enum** (short for *enumeration*) is a way to create **your own list of allowed values**.

Think of a **restaurant menu with only three sizes: Small, Medium, Large**. You cannot order "Huge" or "Mediun". You must pick one from the list. An enum is that menu, and Java is the waiter who rejects anything not on it.

The values in the list are called **constants**. A constant is a value that never changes (like a `final` variable).

---

## 3. Creating Your First Enum

```java
enum Level {
    LOW,
    MEDIUM,
    HIGH
}
```

Reading it piece by piece:

| Part | Meaning |
|---|---|
| `enum` | The keyword that says "I'm creating a list of allowed values". |
| `Level` | The **name** of your list. It also becomes a new **type**, like `int` or `String`, but one you invented. |
| `LOW, MEDIUM, HIGH` | The allowed values (the constants). |

**Rules to remember:**

1. Use the keyword `enum`.
2. Separate the values with **commas**.
3. Write the values in **UPPERCASE**. This is the Java convention for constants.

---

## 4. Using an Enum

Once `Level` exists, you can create a variable of type `Level`, just like you create an `int` or a `String` variable:

```java
Level myVar = Level.MEDIUM;
System.out.println(myVar);
```

**Output:**

```
MEDIUM
```

To pick a value, write **the enum name, a dot, then the value**: `Level.MEDIUM`.

Now the typo problem is solved:

```java
Level myVar = Level.MEDUIM;   // COMPILE ERROR: Java tells you immediately
Level myVar = 7;              // COMPILE ERROR: only LOW, MEDIUM, HIGH are allowed
```

Java catches your mistake **before the program even runs**.

---

## 5. A Complete Program

Here is a full program you can copy and run. The enum is placed **inside** the `Main` block, but it can also go outside (see the next section).

```java
public class Main {

    enum Level {
        LOW,
        MEDIUM,
        HIGH
    }

    public static void main(String[] args) {
        Level myVar = Level.MEDIUM;
        System.out.println(myVar);
    }
}
```

---

## 6. Where Do You Write the Enum?

You have two choices.

**Option A: Outside the main class (above it):**

```java
enum Level {
    LOW,
    MEDIUM,
    HIGH
}

public class Main {
    public static void main(String[] args) {
        Level myVar = Level.MEDIUM;
        System.out.println(myVar);
    }
}
```

**Option B: Inside the main class:**

```java
public class Main {
    enum Level {
        LOW,
        MEDIUM,
        HIGH
    }

    public static void main(String[] args) {
        Level myVar = Level.MEDIUM;
        System.out.println(myVar);
    }
}
```

Both work the same way for what you are doing now.

---

## 7. Enums and `switch`

Enums fit perfectly with the `switch` statement you already know. Since the list of possible values is small and fixed, you can handle each one:

```java
Level myVar = Level.HIGH;

switch (myVar) {
    case LOW:
        System.out.println("Everything is calm.");
        break;
    case MEDIUM:
        System.out.println("Be careful.");
        break;
    case HIGH:
        System.out.println("Danger!");
        break;
}
```

**Output:**

```
Danger!
```

> **Notice:** inside `case`, write just `LOW`, not `Level.LOW`.

The usual switch rules still apply: `break` stops the switch after a match, and `default` runs if nothing matches.

---

## 8. Three Handy Tools That Come With Every Enum

Java gives every enum some ready-made helpers. You do not have to write them.

### a) `values()`: get the whole list

It gives you all the values, in the order you wrote them. It is perfect for a loop.

```java
for (Level l : Level.values()) {
    System.out.println(l);
}
```

**Output:**

```
LOW
MEDIUM
HIGH
```

### b) `valueOf()`: turn text into an enum value

Useful when the user types something and you need to convert it:

```java
Level l = Level.valueOf("HIGH");
System.out.println(l);    // HIGH
```

The text must match **exactly** (`"high"` or `"Hight"` will crash your program with an error). Also note the capital **O** in `valueOf`.

### c) `equals()`: compare two values

```java
Level a = Level.LOW;
Level b = Level.LOW;

System.out.println(a.equals(b));           // true
System.out.println(a.equals(Level.HIGH));  // false
```

---

## 9. Things You Cannot Do With Enums

Enums are strict on purpose. That is what makes them safe.

- **You cannot change the values.** They are constants, so `Level.LOW` is always `Level.LOW`.
- **You cannot add new values while the program runs.** The list is fixed when you write it.
- **You cannot create your own copies with `new`.** Writing `new Level()` is an error. You only use the values you listed.

---

## 10. Going Further (Optional, for Later)

Once you learn about classes and objects, you will find that an enum can also **store extra information** with each value, for example giving `LOW` the number `1`, or a description. That is why your slides call an enum "a special class". For now, you can safely ignore this.

---

## 11. Quick Summary

| Idea | In one line |
|---|---|
| What is an enum? | Your own fixed list of allowed values. |
| Why use it? | Prevents typos and invalid values, and makes code easier to read. |
| How to create | `enum Name { VALUE1, VALUE2, VALUE3 }` |
| How to use | `Name variable = Name.VALUE1;` |
| Naming | Enum name starts with a capital letter, values are UPPERCASE. |
| With `switch` | Works great; use just the value name in `case`. |
| Helpers | `values()` (the list), `valueOf()` (text to value), `equals()` (compare). |
| Limits | Values are fixed; you cannot use `new` on an enum. |

---

## 12. Practice Time

1. Create an enum called `Day` with the values `SATURDAY`, `SUNDAY`, `MONDAY`.
2. Make a variable of type `Day` and print it.
3. Use a `switch` to print `"Weekend!"` for `SATURDAY` and `"Work time"` for the others.
4. Use a `for` loop with `values()` to print all the days.

---

## References

- w3schools.com
- GeeksforGeeks
- Mohamed El Desouki, Java on YouTube
