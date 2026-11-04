# Java Enums: Tracing, Debugging and Coding

*Scope: Tutorial 2 slides (enum syntax and rules, `switch`, and the `values()`, `valueOf()`, `equals()` methods).*

Each question has its answer directly under it. Try it yourself first, then reveal the answer.

---

## Question 1: Tracing

What is the exact output of this program?

```java
public class Main {
    enum Level {
        LOW,
        MEDIUM,
        HIGH
    }

    public static void main(String[] args) {
        Level a = Level.LOW;
        Level b = Level.valueOf("HIGH");
        Level c = a;

        System.out.println(a.equals(b));
        System.out.println(a.equals(c));

        for (Level l : Level.values()) {
            if (l.equals(a)) {
                System.out.println(l + " is the start");
            } else {
                System.out.println(l);
            }
        }
    }
}
```

### Answer

**Trace:**

| Step | Value |
|---|---|
| `a` | `Level.LOW` |
| `b` | `Level.HIGH` (converted from the text `"HIGH"`) |
| `c` | `Level.LOW` (a copy of `a`) |

- `a.equals(b)` compares `LOW` with `HIGH`, so it is `false`.
- `a.equals(c)` compares `LOW` with `LOW`, so it is `true`.
- `values()` gives `LOW, MEDIUM, HIGH` in the order they were declared. For `LOW`, the `if` is true. For the other two, the `else` runs.

**Output:**

```
false
true
LOW is the start
MEDIUM
HIGH
```

---

## Question 2: Debugging (Compile Errors)

The code below has **3 errors**. Find each one, explain why it is wrong, and write the corrected code.

```java
enum Level {
    LOW; MEDIUM; HIGH
}

public class Main {
    public static void main(String[] args) {
        Level a = new Level();
        Level b = "HIGH";
        System.out.println(a);
        System.out.println(b);
    }
}
```

### Answer

| # | Error | Why it is wrong | Fix |
|---|---|---|---|
| 1 | `LOW; MEDIUM; HIGH` | Enum constants must be separated by **commas**, not semicolons. | `LOW, MEDIUM, HIGH` |
| 2 | `new Level()` | An enum **cannot be used to create objects**. You only use the constants you listed. | `Level.LOW` |
| 3 | `Level b = "HIGH";` | A `Level` variable can only hold a `Level` constant, not a `String`. | `Level.HIGH` (or `Level.valueOf("HIGH")` to convert the text) |

**Corrected code:**

```java
enum Level {
    LOW, MEDIUM, HIGH
}

public class Main {
    public static void main(String[] args) {
        Level a = Level.LOW;
        Level b = Level.valueOf("HIGH");
        System.out.println(a);
        System.out.println(b);
    }
}
```

**Output:**

```
LOW
HIGH
```

---

## Question 3: Tracing (Enum with `switch`)

What is the exact output? Look carefully at the `break` statements.

```java
enum Size {
    SMALL, MEDIUM, LARGE
}

public class Main {
    public static void main(String[] args) {
        Size s = Size.valueOf("MEDIUM");
        int price = 0;

        switch (s) {
            case SMALL:
                price = 10;
            case MEDIUM:
                price = 20;
            case LARGE:
                price = 30;
                break;
            default:
                price = 0;
        }

        System.out.println(price);
        System.out.println(Size.SMALL.equals(s));
    }
}
```

### Answer

**Trace:**

1. `s` becomes `Size.MEDIUM`.
2. The `switch` jumps straight to `case MEDIUM:` and sets `price = 20`.
3. There is **no `break`** after it, so Java keeps going into `case LARGE:` and sets `price = 30`.
4. `break` finally stops the switch. `default` is never reached.
5. `Size.SMALL.equals(s)` compares `SMALL` with `MEDIUM`, so it is `false`.

**Output:**

```
30
false
```

> **Lesson:** without `break`, a `switch` "falls through" into the next case.

---

## Question 4: Debugging (Logic and Runtime Errors)

A programmer wants the program to print **only** `Danger!` for `"high"`, and only the matching message for any other level. But the program crashes, and it would also print too much for other levels.

```java
enum Level {
    LOW, MEDIUM, HIGH
}

public class Main {
    public static void main(String[] args) {
        Level l = Level.valueOf("high");

        switch (l) {
            case LOW:
                System.out.println("Calm");
            case MEDIUM:
                System.out.println("Careful");
            case HIGH:
                System.out.println("Danger!");
        }
    }
}
```

**a)** What happens when you run this code, and why?

**b)** Find the second bug.

**c)** If you fix **only** the first bug but the level were `MEDIUM`, what would be printed?

**d)** Write the fully corrected program.

### Answer

**a)** The program **crashes** with an `IllegalArgumentException`. `valueOf()` needs the text to match the constant name **exactly**, and `"high"` (lowercase) does not match `HIGH`. The fix is `Level.valueOf("HIGH")`.

**b)** The `case` blocks are **missing `break`** statements, so execution falls through into the following cases.

**c)** `MEDIUM` would print both lines, because it falls through into `HIGH`:

```
Careful
Danger!
```

**d) Corrected program:**

```java
enum Level {
    LOW, MEDIUM, HIGH
}

public class Main {
    public static void main(String[] args) {
        Level l = Level.valueOf("HIGH");

        switch (l) {
            case LOW:
                System.out.println("Calm");
                break;
            case MEDIUM:
                System.out.println("Careful");
                break;
            case HIGH:
                System.out.println("Danger!");
                break;
        }
    }
}
```

**Output:**

```
Danger!
```

---

## Question 5: Writing Code

Write a complete Java program that:

1. Defines an enum called `Season` with the constants `WINTER`, `SPRING`, `SUMMER`, `AUTUMN`.
2. Uses `values()` in a loop to display the available seasons.
3. Asks the user to type a season **in uppercase** and reads it with `Scanner`.
4. Converts the text to a `Season` using `valueOf()`.
5. Uses a `switch` on the `Season` to print a message:
   - `WINTER`: `Stay warm!`
   - `SPRING`: `Flowers are blooming!`
   - `SUMMER`: `Time for the beach!`
   - `AUTUMN`: `Leaves are falling!`

**Example run:**

```
Available seasons:
WINTER
SPRING
SUMMER
AUTUMN
Enter a season: SUMMER
Time for the beach!
```

### Answer

```java
import java.util.Scanner;

public class Main {

    enum Season {
        WINTER, SPRING, SUMMER, AUTUMN
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 2. Display the available seasons
        System.out.println("Available seasons:");
        for (Season s : Season.values()) {
            System.out.println(s);
        }

        // 3. Read the user's choice
        System.out.print("Enter a season: ");
        String text = input.next();

        // 4. Convert the text to an enum constant
        Season chosen = Season.valueOf(text);

        // 5. React to the chosen season
        switch (chosen) {
            case WINTER:
                System.out.println("Stay warm!");
                break;
            case SPRING:
                System.out.println("Flowers are blooming!");
                break;
            case SUMMER:
                System.out.println("Time for the beach!");
                break;
            case AUTUMN:
                System.out.println("Leaves are falling!");
                break;
        }
    }
}
```

**Key points:**

- Inside `case`, write only the constant name (`WINTER`), not `Season.WINTER`.
- Each `case` ends with `break` so the switch does not fall through.
- `valueOf()` is case-sensitive. If the user types `summer`, the program crashes with an `IllegalArgumentException`, which is why the question asks for uppercase input.
