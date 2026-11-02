# Java Conditional Statements: `if`, `else`, `switch`
**Explanation of Lecture 3 (Programming Principles SBE G107) + best practices + extra important notes**

---

## Table of Contents
1. [Logical Conditions (Boolean expressions)](#1-logical-conditions)
2. [The `if` statement](#2-the-if-statement)
3. [The `else` statement](#3-the-else-statement)
4. [The `else if` statement](#4-the-else-if-statement) 
5. [Short-hand if...else (Ternary operator)](#5-short-hand-ifelse-ternary-operator)
6. [The `switch` statement](#6-the-switch-statement)
7. [Exercise: greatest of three numbers (and why 2 versions fail)](#7-exercise-greatest-of-three-numbers)
8. [Nested `if`](#8-nested-if)
9. [Best practices summary](#9-best-practices-summary)
10. [Common mistakes](#10-common-mistakes)
11. [Extra: `if` vs `switch`, which one to use?](#11-if-vs-switch-which-one-to-use)
12. [Practice questions](#12-practice-questions)

---

## 1. Logical Conditions

A **condition** is an expression that evaluates to a `boolean`: either `true` or `false`. Conditional statements use it to **perform different actions for different decisions**.

### Comparison operators

| Meaning | Operator | Example | Group |
|---|---|---|---|
| Equal to | `==` | `x == y` | Equality |
| Not equal | `!=` | `x != y` | Equality |
| Greater than | `>` | `x > y` | Comparison |
| Less than | `<` | `x < y` | Comparison |
| Greater than or equal | `>=` | `x >= y` | Comparison |
| Less than or equal | `<=` | `x <= y` | Comparison |

### Slide example

```java
int x = 10;
int y = 25;
boolean z = x > y;      // 10 > 25 -> false
System.out.println(z);  // prints: false
```

The result of a comparison can be **stored in a `boolean` variable** and used later in an `if`.

### Logical operators (needed for the exercise later)

| Operator | Name | Meaning |
|---|---|---|
| `&&` | AND | true only if **both** sides are true |
| `\|\|` | OR | true if **at least one** side is true |
| `!` | NOT | flips true to false and vice versa |

### Important extra notes
- **`=` vs `==`**: `=` assigns a value, `==` compares. Writing `if (x = 5)` is a compile error for `int` in Java (good), but `if (flag = true)` with a `boolean` compiles and silently assigns, which is a nasty bug.
- **Never compare `String`s with `==`.** `==` checks whether both variables point to the *same object*, not whether the text is equal. Use `.equals()`:
  ```java
  String s = "yes";
  if (s.equals("yes")) { ... }          // correct
  if ("yes".equals(s)) { ... }          // even safer: no NullPointerException if s is null
  if (s.equalsIgnoreCase("YES")) { ... } // ignore upper/lower case
  ```
- **Floating-point numbers (`double`, `float`)** should not be compared with `==` because of rounding errors (`0.1 + 0.2 == 0.3` is `false`). Compare with a small tolerance: `Math.abs(a - b) < 1e-9`.
- **Short-circuit evaluation**: in `a && b`, if `a` is false, `b` is **not evaluated**. In `a || b`, if `a` is true, `b` is not evaluated. This lets you write safe code:
  ```java
  if (name != null && name.length() > 0) { ... }  // safe: length() is never called on null
  ```

---

## 2. The `if` statement

Executes a block of code **only if** the condition is `true`.

```java
if (condition) {
    // runs only if condition is true
}
```

### Slide examples

**Testing values:**
```java
if (25 > 10) {
    System.out.println("25 is greater than 10");
}
// Output: 25 is greater than 10
```

**Testing variables** (more useful in real programs, because values change):
```java
int x = 25;
int y = 10;
if (x > y) {
    System.out.println("x is greater than y");
}
// Output: x is greater than y
```

### Best practices
- **Always use curly braces `{ }`**, even for a single statement. Without braces only the *first* line belongs to the `if`:
  ```java
  if (x > y)
      System.out.println("A");
      System.out.println("B");   // ALWAYS runs! The indentation is misleading
  ```
- **Never put a semicolon right after the condition:**
  ```java
  if (x > y);          // <- empty statement! the block below always runs
  {
      System.out.println("x is greater");
  }
  ```
- The condition **must** be a `boolean`. Unlike C/C++, Java does not treat `0` or `1` as false/true.

---

## 3. The `else` statement

Runs when the **same condition is false**. Exactly **one** of the two blocks runs, never both, never none.

```java
if (condition) {
    // runs if condition is true
} else {
    // runs if condition is false
}
```

### Slide example

```java
int time = 8;
if (time < 12) {
    System.out.println("Good Morning!");
} else {
    System.out.println("Good Afternoon!");
}
// Output: Good Morning!
```
With `time = 13`: `13 < 12` is false, so the output is **Good Afternoon!**

### Best practice
- Use `else` when there are exactly **two** possible outcomes. If you find yourself writing `if (x > 5)` followed by `if (x <= 5)`, use `else` instead (shorter, and you cannot make a mistake in the second condition).

---

## 4. The `else if` statement

Tests a **new condition** when the previous one(s) were false. Use it when there are **more than two** possible outcomes.

```java
if (condition1) {
    // runs if condition1 is true
} else if (condition2) {
    // runs if condition1 is false AND condition2 is true
} else {
    // runs if condition1 is false AND condition2 is false
}
```

### Slide example

```java
int time = 22;
if (time < 12) {
    System.out.println("Good Morning!");
} else if (time < 16) {
    System.out.println("Good Afternoon!");
} else {
    System.out.println("Good Evening!");
}
// Output: Good Evening!
```

**Trace for `time = 22`:** `22 < 12`? no, then `22 < 16`? no, then the `else` block runs: **Good Evening!**

### Key concepts
- Conditions are checked **from top to bottom**, and **the first true one wins**. The rest of the chain is skipped.
- That is why `else if (time < 16)` does not need to say `time >= 12 && time < 16`. We only reach it when `time < 12` was already false. **Order matters!**
- The final `else` is optional, but it is a good "catch everything else" safety net.

### Best practices
- Order conditions from **most specific to most general**, or from **most likely to least likely**.
- Think about **boundary values** (11, 12, 15, 16...) and **invalid input** (negative numbers, `time = 30`). The example above would print "Good Evening!" for `time = 30` or `time = -5`. In a real program, validate the input first.
- Avoid magic numbers. Name them:
  ```java
  final int NOON = 12;
  final int EVENING_START = 16;
  ```

---

## 5. Short-hand if...else (Ternary operator)

It is called **ternary** because it has **three operands**. It replaces a simple `if...else` with a single line.

```java
variable = (condition) ? expressionIfTrue : expressionIfFalse;
```

### Slide examples

```java
int time = 8;
String result = (time < 12) ? "Good Morning!" : "Good Afternoon";
System.out.println(result);   // Good Morning!
```

You can also use it directly inside `println`:
```java
System.out.println((time < 12) ? "Good Morning!" : "Good Afternoon");
```

### Extra notes and best practices
- The ternary is an **expression** (it produces a value), while `if` is a **statement** (it does not). That is why you can assign it to a variable.
- Both result expressions must have **compatible types**.
- Use it only for **simple** choices. **Do not nest ternaries**, because they become unreadable:
  ```java
  // Hard to read, use if / else if instead
  String s = a > b ? (b > c ? "X" : "Y") : (a > c ? "Z" : "W");
  ```
- Good use cases: choosing a label, a default value, or a min/max:
  ```java
  int max = (a > b) ? a : b;
  String status = (age >= 18) ? "Adult" : "Minor";
  ```

---

## 6. The `switch` statement

Selects **one of many code blocks** to execute. It is used **instead of writing many `if...else if` statements** when you compare **one expression against fixed values**.

```java
switch (expression) {
    case x:
        // code block
        break;
    case y:
        // code block
        break;
    default:
        // code block
}
```

### How it works
1. The `expression` is evaluated **once**.
2. Its value is compared with each `case` label.
3. If there is a match, the code after that case runs.
4. `break` jumps out of the switch.
5. If nothing matches, `default` runs (if it exists).

### Slide example (day names)

```java
int day = 4;
switch (day) {
    case 1: System.out.println("Monday");    break;
    case 2: System.out.println("Tuesday");   break;
    case 3: System.out.println("Wednesday"); break;
    case 4: System.out.println("Thursday");  break;
    case 5: System.out.println("Friday");    break;
    case 6: System.out.println("Saturday");  break;
    case 7: System.out.println("Sunday");    break;
}
// Output: Thursday
```

With `day = 8` and **no `default`**, no case matches, so **nothing is printed** (that is the empty black box on the slide).

### The `default` keyword
`default` specifies code to run **if there is no case match**. It is perfect for error messages:

```java
int day = 8;
switch (day) {
    case 1: System.out.println("Monday"); break;
    // ... cases 2 to 7 ...
    default:
        System.out.println("Error! you have entered a wrong number of day!");
        System.out.println("please enter a number between 1-7");
}
```

### The `break` keyword (from the slide)
- When Java reaches `break`, it **exits the switch block** and stops testing further cases.
- Once a match is found and the job is done, there is no need for more testing, so `break` also saves execution time.

### **Very important extra: fall-through**
If you **forget `break`**, Java does **not** stop. It continues executing the code of the **next cases** too, even though they do not match. This is called *fall-through*:

```java
int day = 2;
switch (day) {
    case 1: System.out.println("Monday");
    case 2: System.out.println("Tuesday");   // match, starts here
    case 3: System.out.println("Wednesday"); // also runs (no break above)
    case 4: System.out.println("Thursday");  // also runs
}
// Output: Tuesday  Wednesday  Thursday
```

Fall-through is sometimes **useful on purpose**, to group cases that share the same code:

```java
switch (day) {
    case 6:
    case 7:
        System.out.println("Weekend");
        break;
    case 1: case 2: case 3: case 4: case 5:
        System.out.println("Weekday");
        break;
    default:
        System.out.println("Invalid day");
}
```

### Extra: what types can a `switch` use?
- Allowed: `byte`, `short`, `char`, `int` (and their wrappers), **`String`** (Java 7+), and **`enum`**.
- **Not allowed:** `long`, `float`, `double`, `boolean`.
- `case` values must be **constants** (literals or `final` variables) and must be **unique**.
- Switching on a `String` is **case-sensitive** and throws a `NullPointerException` if the string is `null`.

```java
String cmd = "start";
switch (cmd) {
    case "start": System.out.println("Starting..."); break;
    case "stop":  System.out.println("Stopping..."); break;
    default:      System.out.println("Unknown command");
}
```

### Extra: modern switch (Java 14+)
Newer Java versions have a cleaner syntax with **arrows**: no `break` needed, no fall-through, and `switch` can **return a value**:

```java
int day = 4;
String name = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    case 4 -> "Thursday";
    case 5 -> "Friday";
    case 6 -> "Saturday";
    case 7 -> "Sunday";
    default -> "Invalid day";
};
System.out.println(name);   // Thursday

// Multiple labels in one case
String type = switch (day) {
    case 6, 7 -> "Weekend";
    default   -> "Weekday";
};
```
For your course, learn the classic `case ... break` form first (it is what the slides use and what exams ask). Then know the arrow form exists, and prefer it in new projects if your Java version is 14 or newer.

### Best practices for `switch`
- **Always add `default`**, even if you think all values are covered.
- **Never forget `break`** (unless you want fall-through, and in that case add a comment `// fall through`).
- Keep each case short. If a case needs a lot of code, call a method.
- Put `default` last by convention.

---

## 7. Exercise: greatest of three numbers

**Task:** check three numbers and print the greatest one.

### Attempt 1: compile error

```java
int x = 80, y = 5, z = 10;

if (x > y > z) {          // ERROR
    System.out.println("The greatest number is x=" + x);
} else if (y > x > z) {   // ERROR
    ...
}
```

**Error:** `bad operand types for binary operator '>'  (first type: boolean, second type: int)`

**Why?** Java evaluates `x > y > z` from left to right as `(x > y) > z`. The part `(x > y)` is a **boolean**, and you cannot compare a `boolean` with an `int`. Math notation like `x > y > z` does **not** work in Java.

**Fix:** split it into two conditions joined by `&&`.

### Attempt 2: compiles, but gives the WRONG answer (the "Why???" slide)

```java
int x = 80, y = 5, z = 10;

if (x > y && y > z) {            // 80 > 5 true, 5 > 10 false -> false
    System.out.println("The greatest number is x=" + x);
} else if (y > x && x > z) {     // 5 > 80 false              -> false
    System.out.println("The greatest number is y=" + y);
} else {                          // runs!
    System.out.println("The greatest number is z=" + z);
}
// Output: The greatest number is z=10   (WRONG, x=80 is the greatest)
```

**Why is it wrong?** The conditions test the **full ordering** (`x > y > z`, meaning x is first, y is second, z is third). They do **not** test "is x the greatest?". Here the order is x > z > y, so `x > y && y > z` is false, and the `else` wrongly assumes z must be the greatest.

### Attempt 3: correct

```java
int x = 80, y = 5, z = 10;

if (x > y && x > z) {            // is x bigger than BOTH others?
    System.out.println("The greatest number is x=" + x);
} else if (y > x && y > z) {     // is y bigger than BOTH others?
    System.out.println("The greatest number is y=" + y);
} else {
    System.out.println("The greatest number is z=" + z);
}
// Output: The greatest number is x=80
```

**Lesson:** to find the greatest, compare **one number against both of the others**.

### Extra: a bug that remains (ties)
What if `x = 10, y = 10, z = 5`? Then `x > y` is false and `y > x` is false, so the code falls to `else` and prints **z=5**, which is wrong. Use `>=`:

```java
if (x >= y && x >= z) {
    System.out.println("The greatest number is x=" + x);
} else if (y >= x && y >= z) {
    System.out.println("The greatest number is y=" + y);
} else {
    System.out.println("The greatest number is z=" + z);
}
```

### Extra: cleaner alternatives

**A) Keep a running maximum** (scales to any amount of numbers):
```java
int max = x;
if (y > max) max = y;
if (z > max) max = z;
System.out.println("The greatest number is " + max);
```

**B) Built-in `Math.max`:**
```java
int max = Math.max(x, Math.max(y, z));
System.out.println("The greatest number is " + max);
```

**C) Ternary:**
```java
int max = (x > y) ? ((x > z) ? x : z) : ((y > z) ? y : z);
```

Alternative A is usually the best: short, readable, no ties problem.

---

## 8. Nested `if`

A **nested if** is an `if` statement **inside another `if`** (or inside an `else`).

```java
if (condition1) {
    if (condition2) {
        // runs only if condition1 AND condition2 are true
    }
}
```

### Slide example and trace

```java
if (a > b) {
    if (b > c) {
        System.out.println("Spam Please!");
    } else {
        System.out.println("It's a late parrot!");
    }
} else if (b > c) {
    System.out.println("Cheese Shop");
    if (a >= c) {
        System.out.println("Cheddar");
    } else if (a < b) {
        System.out.println("Gouda");
    } else if (c == b) {
        System.out.println("Swiss");
    }
} else {
    System.out.println("Trees");
    if (a == b) {
        System.out.println("Chestnut");
    } else {
        System.out.println("Larch");
    }
}
System.out.println("Done");
```

The last line `"Done"` is **outside** all the `if`s, so it **always** prints.

| Case | (a, b, c) | Path through the code | Output |
|---|---|---|---|
| a) | 3, 4, 5 | `3>4` no, `4>5` no, so the final `else`: `3==4` no | `Trees`, `Larch`, `Done` |
| b) | 3, 3, 3 | `3>3` no, `3>3` no, so the final `else`: `3==3` yes | `Trees`, `Chestnut`, `Done` |
| c) | 5, 4, 3 | `5>4` yes, then `4>3` yes | `Spam Please!`, `Done` |
| d) | 3, 5, 2 | `3>5` no, `5>2` yes, then `3>=2` yes | `Cheese Shop`, `Cheddar`, `Done` |
| e) | 5, 4, 7 | `5>4` yes, then `4>7` no | `It's a late parrot!`, `Done` |
| f) | 3, 3, 2 | `3>3` no, `3>2` yes, then `3>=2` yes | `Cheese Shop`, `Cheddar`, `Done` |

### Interesting observation
`"Swiss"` can **never** be printed. To reach that branch we need `b > c`, `a >= c` false (so `a < c`), which gives `a < c < b`, so `a < b` is always true and `"Gouda"` is printed first. This is *dead code*. Tracing nested logic carefully helps you find such issues.

### How to trace nested ifs (exam technique)
1. Write the values of the variables.
2. Evaluate conditions **top to bottom**; stop at the first true one in each chain.
3. Go **inside** the block that ran, and repeat.
4. After the whole structure, continue with the next statement (`Done`).

### Best practices
- Match every `{` with a `}` and use **consistent indentation** (IDEs can auto-format: `Ctrl+Shift+F` in Eclipse/IntelliJ).
- **Avoid deep nesting** (more than 2 to 3 levels). Alternatives:

  **Combine conditions with `&&`:**
  ```java
  // Instead of
  if (age >= 18) {
      if (hasId) {
          System.out.println("Entry allowed");
      }
  }
  // Write
  if (age >= 18 && hasId) {
      System.out.println("Entry allowed");
  }
  ```

  **Guard clauses (early return)**, which reduce nesting inside methods:
  ```java
  static void process(int age, boolean hasId) {
      if (age < 18) {
          System.out.println("Too young");
          return;
      }
      if (!hasId) {
          System.out.println("ID required");
          return;
      }
      System.out.println("Entry allowed");
  }
  ```

- **Dangling else:** an `else` always belongs to the **nearest** `if`, regardless of indentation. Use braces to make your intention clear.

---

## 9. Best practices summary

1. **Always use braces** `{ }`, even for one-line bodies.
2. **Use `.equals()` for Strings**, never `==`.
3. **Don't write `x > y > z`**; use `x > y && y > z`.
4. **Order matters** in `else if` chains: the first true condition wins.
5. **Use `else`** for a two-way choice; **`else if`** for several ranges; **`switch`** for one value against fixed constants.
6. **Always include `default`** in a `switch`, and **don't forget `break`**.
7. **Don't compare booleans to `true`/`false`:**
   ```java
   if (isReady == true) { }   // redundant
   if (isReady) { }           // better
   if (!isReady) { }          // better than isReady == false
   ```
8. **Give complex conditions a name:**
   ```java
   boolean isAdult = age >= 18;
   boolean hasTicket = ticket != null;
   if (isAdult && hasTicket) { ... }
   ```
9. **Avoid magic numbers**: use named constants.
10. **Keep nesting shallow**: combine conditions or use early returns.
11. **Test boundary values** (e.g. 11, 12, 13 for `time < 12`) and **invalid inputs**.
12. **Use the ternary only for simple expressions**, never nested.
13. Keep conditions **simple and readable**: if you need to re-read it three times, split it.

---

## 10. Common mistakes

| Mistake | Problem | Fix |
|---|---|---|
| `if (x = 5)` | Assignment instead of comparison | `if (x == 5)` |
| `if (s == "yes")` | Compares object references, not text | `if (s.equals("yes"))` |
| `if (x > y > z)` | Compile error (boolean vs int) | `if (x > y && y > z)` |
| `if (x > 5);` | Empty statement; the block always runs | Remove the `;` |
| Missing braces | Only the first line belongs to the `if` | Always use `{ }` |
| Missing `break` in `switch` | Fall-through into the next cases | Add `break;` |
| No `default` in `switch` | Invalid values silently ignored | Add `default:` |
| `switch` on `double`/`long`/`boolean` | Not allowed | Use `if...else` |
| Duplicate `case` values | Compile error | Keep each case unique |
| Wrong `else if` order | A broader condition hides a specific one | Order from specific to general |
| Comparing doubles with `==` | Rounding errors | Use a tolerance |

---

## 11. Extra: `if` vs `switch`, which one to use?

| Use `if / else if` when | Use `switch` when |
|---|---|
| Conditions are **ranges** (`age >= 18`, `time < 12`) | Comparing **one variable against specific constant values** |
| Conditions combine several variables (`a > b && c < d`) | Types are `int`, `char`, `String`, `enum` (and wrappers) |
| You need `&&`, `\|\|`, `!` | There are many options (3+), so a switch is more readable |
| Types are `double`, `long`, `boolean` | You want to group cases (`case 6: case 7:`) |

**Example:** menu choices (1, 2, 3, 4) or day numbers fit `switch`. Grade ranges (90+, 80+, 70+) fit `if / else if`.

---

## 12. Practice questions

1. Write a program that reads a number and prints whether it is **positive, negative, or zero**.
2. Write a program that reads an integer `age` and prints `"Adult"` or `"Minor"` using the **ternary operator**.
3. Convert a **score** into a letter grade (A: 90+, B: 80+, C: 70+, D: 60+, F: below 60) using `if / else if`. Why can't you use `switch` here easily?
4. Use `switch` to print the **name of the month** from 1 to 12, with a `default` error message.
5. Write a **simple calculator**: read two numbers and an operator (`+ - * /`), use `switch` on the `char` operator, and handle **division by zero**.
6. Find the **smallest** of three numbers (watch out for ties).
7. Check whether a **year is a leap year**: divisible by 4, except years divisible by 100, unless also divisible by 400. (Use `&&`, `||`, `%`.)
8. Trace the nested-if example for `(a, b, c) = (2, 1, 1)` and `(1, 2, 3)` by hand, then verify by running it.

---

*Tip: type the examples yourself and change the values, since you only really understand conditionals once you have traced them by hand and then confirmed by running the code.*
