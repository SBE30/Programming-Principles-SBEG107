# Java Syntax & Logic Fundamentals

A reference guide covering type casting, operators, Strings, the `Math` class, and booleans in Java.

---

## 1. Type Casting

Java is **statically typed** — every variable has a declared type, and converting between types (casting) is often necessary.

### 1.1 Implicit Casting (Widening)

Happens automatically when converting a **smaller** type to a **larger** type. No data is lost.

```java
int myInt = 9;
double myDouble = myInt; // int -> double, automatic
System.out.println(myDouble); // 9.0
```

Widening order (smaller → larger):
```
byte -> short -> int -> long -> float -> double
```
(`char` also widens to `int`.)

### 1.2 Explicit Casting (Narrowing)

Required when converting a **larger** type to a **smaller** one. You must manually cast using `(type)`, and data loss/precision loss can occur.

```java
double myDouble = 9.78;
int myInt = (int) myDouble; // manual casting
System.out.println(myInt); // 9 (decimal part is truncated, not rounded)
```

```java
int x = 130;
byte y = (byte) x; // byte max is 127, so this overflows
System.out.println(y); // -126 (wraps around)
```

### 1.3 Casting with `int` and `char`

```java
char letter = 'A';
int code = letter;        // implicit: 65
char back = (char) 66;    // explicit: 'B'
```

### 1.4 String ↔ Number Conversions

These aren't "casts" in the strict sense (Strings and primitives aren't related by inheritance), but they're the practical equivalent:

```java
// Number to String
int num = 5;
String str = String.valueOf(num);   // "5"
String str2 = num + "";             // "5" (less preferred)

// String to Number
String s = "42";
int n = Integer.parseInt(s);
double d = Double.parseDouble("3.14");
```

### 1.5 Object Casting (brief preview)

In OOP, casting also applies to objects in an inheritance hierarchy (e.g., `(Dog) someAnimal`). This "upcasting/downcasting" concept builds directly on primitive casting and is covered in more depth once classes and inheritance are introduced.

---

## 2. Operators

### 2.1 Arithmetic Operators

| Operator | Name | Example | Result |
|---|---|---|---|
| `+` | Addition | `5 + 3` | `8` |
| `-` | Subtraction | `5 - 3` | `2` |
| `*` | Multiplication | `5 * 3` | `15` |
| `/` | Division | `5 / 3` | `1` (int division truncates) |
| `%` | Modulus (remainder) | `5 % 3` | `2` |
| `++` | Increment | `x++` | adds 1 |
| `--` | Decrement | `x--` | subtracts 1 |

**Integer division vs. floating-point division:**
```java
System.out.println(5 / 2);     // 2   (int / int = int)
System.out.println(5.0 / 2);   // 2.5 (double involved = double result)
```

### 2.2 Assignment Operators

| Operator | Example | Same as |
|---|---|---|
| `=` | `x = 5` | `x = 5` |
| `+=` | `x += 3` | `x = x + 3` |
| `-=` | `x -= 3` | `x = x - 3` |
| `*=` | `x *= 3` | `x = x * 3` |
| `/=` | `x /= 3` | `x = x / 3` |
| `%=` | `x %= 3` | `x = x % 3` |

### 2.3 Comparison Operators

Used mainly in conditions; always return a `boolean`.

| Operator | Meaning |
|---|---|
| `==` | equal to |
| `!=` | not equal to |
| `>` | greater than |
| `<` | less than |
| `>=` | greater than or equal to |
| `<=` | less than or equal to |

```java
int a = 7, b = 10;
System.out.println(a == b); // false
System.out.println(a < b);  // true
```

### 2.4 Logical Operators

| Operator | Name | Description |
|---|---|---|
| `&&` | Logical AND | true only if both sides are true |
| `\|\|` | Logical OR | true if at least one side is true |
| `!` | Logical NOT | reverses the result |

```java
int age = 25;
boolean hasLicense = true;

if (age >= 18 && hasLicense) {
    System.out.println("Can drive");
}
```

### 2.5 Operator Precedence (common trap)

```java
int result = 5 + 3 * 2; // 11, not 16 — * runs before +
int result2 = (5 + 3) * 2; // 16 — parentheses force order
```

General order (high to low): `()` → `++/--` → `* / %` → `+ -` → comparisons → `&&` → `||` → `=`.

---

## 3. Strings

`String` is not a primitive type — it's a class (an object). Strings in Java are **immutable**: once created, a `String`'s contents never change; operations return a *new* `String`.

### 3.1 Creating Strings

```java
String greeting = "Hello";              // string literal (preferred)
String greeting2 = new String("Hello"); // object form (rarely needed)
```

### 3.2 Concatenation

```java
String first = "John";
String last = "Doe";
String full = first + " " + last; // "John Doe"

String result = "Age: " + 25;     // "Age: 25" (numbers auto-convert)
```

### 3.3 Common String Methods

| Method | Purpose | Example |
|---|---|---|
| `.length()` | number of characters | `"Hello".length()` → `5` |
| `.charAt(i)` | character at index | `"Hello".charAt(1)` → `'e'` |
| `.toUpperCase()` | uppercase copy | `"hi".toUpperCase()` → `"HI"` |
| `.toLowerCase()` | lowercase copy | `"HI".toLowerCase()` → `"hi"` |
| `.trim()` | remove leading/trailing whitespace | `"  hi  ".trim()` → `"hi"` |
| `.substring(a, b)` | slice of the string | `"Hello".substring(1, 3)` → `"el"` |
| `.indexOf(str)` | first index of substring, or -1 | `"Hello".indexOf("l")` → `2` |
| `.replace(a, b)` | replace all occurrences | `"Hello".replace("l", "L")` → `"HeLLo"` |
| `.split(regex)` | break into a `String[]` | `"a,b,c".split(",")` → `["a","b","c"]` |
| `.contains(str)` | does it hold this substring? | `"Hello".contains("ell")` → `true` |
| `.isEmpty()` | is length 0? | `"".isEmpty()` → `true` |

### 3.4 Comparing Strings — the classic pitfall

Never compare String *contents* with `==`; it compares object references (memory addresses), not text. Use `.equals()`.

```java
String a = new String("cat");
String b = new String("cat");

System.out.println(a == b);        // false (different objects)
System.out.println(a.equals(b));   // true  (same content)
```

`String.equalsIgnoreCase()` compares ignoring case.

### 3.5 Strings and Immutability

```java
String s = "Hello";
s.toUpperCase();          // does nothing to s — return value is discarded!
System.out.println(s);    // "Hello"

s = s.toUpperCase();      // must reassign to capture the new String
System.out.println(s);    // "HELLO"
```

---

## 4. The `Math` Class

`java.lang.Math` provides static methods for numeric operations — you never instantiate it (`new Math()`); you call methods directly on the class.

### 4.1 Common Methods

| Method | Purpose | Example |
|---|---|---|
| `Math.max(a, b)` | larger of two values | `Math.max(4, 9)` → `9` |
| `Math.min(a, b)` | smaller of two values | `Math.min(4, 9)` → `4` |
| `Math.abs(x)` | absolute value | `Math.abs(-7)` → `7` |
| `Math.pow(a, b)` | a raised to the power b | `Math.pow(2, 3)` → `8.0` |
| `Math.sqrt(x)` | square root | `Math.sqrt(64)` → `8.0` |
| `Math.round(x)` | rounds to nearest integer | `Math.round(4.6)` → `5` |
| `Math.floor(x)` | rounds down | `Math.floor(4.7)` → `4.0` |
| `Math.ceil(x)` | rounds up | `Math.ceil(4.1)` → `5.0` |
| `Math.random()` | random double, `0.0` to `< 1.0` | `Math.random()` → e.g. `0.732...` |

### 4.2 Constants

```java
System.out.println(Math.PI);  // 3.141592653589793
System.out.println(Math.E);   // 2.718281828459045
```

### 4.3 Generating a Random Integer in a Range

A very common pattern — random int from `min` to `max` (inclusive):

```java
int min = 1, max = 100;
int randomNum = (int) (Math.random() * (max - min + 1)) + min;
```

Note the explicit `(int)` cast — `Math.random()` always returns a `double`, tying this section back to Section 1.

---

## 5. Booleans

`boolean` is a primitive type with exactly two possible values: `true` or `false`. Booleans are the backbone of decision-making (`if`, `while`, etc.) in Java.

### 5.1 Declaring Booleans

```java
boolean isJavaFun = true;
boolean isFishTasty = false;
```

### 5.2 Boolean Expressions

Any expression that evaluates to `true`/`false` is a boolean expression — usually built from comparison or logical operators (Section 2.3–2.4):

```java
int x = 10;
int y = 9;
System.out.println(x > y);        // true
System.out.println(x == y);       // false

boolean isOdd = (x % 2 != 0);     // false — 10 is even
```

### 5.3 Booleans in Control Flow

```java
int age = 20;
boolean canVote = age >= 18;

if (canVote) {
    System.out.println("Eligible to vote");
} else {
    System.out.println("Not eligible yet");
}
```

### 5.4 Combining Booleans

```java
boolean loggedIn = true;
boolean isAdmin = false;

if (loggedIn && !isAdmin) {
    System.out.println("Regular user dashboard");
}
```

### 5.5 Common Pitfall

Don't compare a boolean to `true`/`false` explicitly — it's redundant:

```java
if (isJavaFun == true) { ... }   // works, but unnecessary
if (isJavaFun) { ... }           // idiomatic Java
```

---

## Quick Summary

| Topic | Key takeaway |
|---|---|
| **Type Casting** | Widening is automatic; narrowing needs `(type)` and can lose data |
| **Operators** | Arithmetic, assignment, comparison, logical — mind precedence and `/` vs `%` |
| **Strings** | Immutable objects; compare with `.equals()`, not `==` |
| **Math** | Static utility class — `Math.pow`, `Math.sqrt`, `Math.random`, etc. |
| **Booleans** | Two values only; drive all conditional logic in Java |
