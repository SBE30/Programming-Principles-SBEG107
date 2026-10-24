# Java Loops: A Complete Guide with Best Practices

Loops let you run a block of code repeatedly. Java gives you five main tools:

| Loop | Best used when |
|------|----------------|
| `for` | You know how many iterations you need (or need the index) |
| enhanced `for` (for-each) | You want to visit every element of an array |
| `while` | You don't know the iteration count; loop runs while a condition is true |
| `do-while` | The body must run **at least once** |
| nested loops | You work with 2D data, combinations, or grids |

---

## 1. The `for` Loop

### Syntax

```java
for (initialization; condition; update) {
    // body
}
```

1. **Initialization** runs once, before the loop.
2. **Condition** is checked before every iteration. If `false`, the loop ends.
3. **Update** runs after every iteration.

### Example

```java
for (int i = 0; i < 5; i++) {
    System.out.println("i = " + i);
}
```

Output: `i = 0` ... `i = 4`

### Counting backwards and custom steps

```java
for (int i = 10; i > 0; i--) {          // countdown
    System.out.print(i + " ");
}

for (int i = 0; i <= 100; i += 10) {    // step of 10
    System.out.print(i + " ");
}
```

### Looping over an array with an index

```java
int[] numbers = {10, 20, 30, 40};

for (int i = 0; i < numbers.length; i++) {
    System.out.println("Index " + i + " -> " + numbers[i]);
}
```

### Best practices for `for`

- Use it when you **need the index** or know the iteration count.
- Declare the loop variable **inside** the `for` so its scope is limited to the loop.
- Use `<` with `length` / `size()` (not `<=`) to avoid `ArrayIndexOutOfBoundsException`.
- **Don't modify the loop variable inside the body** (e.g., `i++` in the body). It makes the logic hard to follow.
- Avoid floating-point loop counters:

```java
// BAD: floating-point errors, may run an unexpected number of times
for (double d = 0.0; d != 1.0; d += 0.1) { ... }

// GOOD: use an int counter and compute the value
for (int i = 0; i <= 10; i++) {
    double d = i / 10.0;
}
```

- Use meaningful names when `i` isn't clear (`row`, `col`, `index`, `attempt`).

---

## 2. The Enhanced `for` Loop (for-each)

### Syntax

```java
for (Type element : array) {
    // body
}
```

### Example: array

```java
String[] names = {"Ali", "Sara", "Omar"};

for (String name : names) {
    System.out.println(name);
}
```

### Best practices for for-each

- **Prefer it over the classic `for`** when you don't need the index. It is shorter and removes off-by-one bugs.
- Works on arrays (and on any type that implements `Iterable`).
- Reassigning the loop variable does **not** change the array:

```java
int[] arr = {1, 2, 3};
for (int x : arr) {
    x = x * 2;      // only changes the local copy
}
// arr is still {1, 2, 3}
```

- If you need to modify elements of an array, use the classic `for` with an index.
- You can use `final` or `var` for the element: `for (var name : names)`.

### Bonus: `forEach` with lambdas (Java 8+)

```java
Arrays.stream(names).forEach(name -> System.out.println(name));
Arrays.stream(names).forEach(System.out::println);   // method reference
```

---

## 3. The `while` Loop

The condition is checked **before** each iteration. If it is `false` at the start, the body never runs.

### Syntax

```java
while (condition) {
    // body
}
```

### Example

```java
int count = 0;

while (count < 5) {
    System.out.println("count = " + count);
    count++;                 // don't forget this!
}
```

### Typical use: unknown number of iterations

```java
Scanner scanner = new Scanner(System.in);

while (scanner.hasNextLine()) {
    String line = scanner.nextLine();
    System.out.println("You typed: " + line);
}
```

### Reading until a sentinel value

```java
int number = scanner.nextInt();
while (number != -1) {
    System.out.println("Got " + number);
    number = scanner.nextInt();
}
```

### Best practices for `while`

- Make sure something inside the loop **changes the condition**, otherwise you get an infinite loop.
- Use it for **condition-driven** loops (reading input, waiting for a state, processing a queue).
- Intentional infinite loops should be obvious and have a clear exit:

```java
while (true) {
    String cmd = scanner.nextLine();
    if (cmd.equals("quit")) {
        break;
    }
    process(cmd);
}
```

- Keep the condition simple. Extract complex conditions into a well-named method or boolean variable.

---

## 4. The `do-while` Loop

The condition is checked **after** the body, so the body always runs **at least once**.

### Syntax

```java
do {
    // body
} while (condition);   // <-- note the semicolon
```

### Example

```java
int i = 10;

do {
    System.out.println("i = " + i);   // prints once even though i < 5 is false
    i++;
} while (i < 5);
```

### Classic use case: menus and input validation

```java
Scanner scanner = new Scanner(System.in);
int choice;

do {
    System.out.println("1) Start  2) Settings  0) Exit");
    choice = scanner.nextInt();
    // handle choice...
} while (choice != 0);
```

```java
int age;
do {
    System.out.print("Enter age (1-120): ");
    age = scanner.nextInt();
} while (age < 1 || age > 120);
```

### `while` vs `do-while`

| | `while` | `do-while` |
|---|---------|------------|
| Condition checked | Before body | After body |
| Minimum runs | 0 | 1 |
| Ends with `;` | No | **Yes** |

### Best practices

- Use it **only when the body must run once** (menus, retry prompts, validation).
- Declare the variable **before** the loop, since the `while` condition can't see variables declared inside the `do` block.

---

## 5. Nested Loops

A loop inside another loop. The inner loop runs completely for **each** iteration of the outer loop.

### Example: multiplication table

```java
for (int i = 1; i <= 5; i++) {
    for (int j = 1; j <= 5; j++) {
        System.out.printf("%4d", i * j);
    }
    System.out.println();
}
```

### Example: patterns

```java
// Right triangle
for (int row = 1; row <= 5; row++) {
    for (int col = 1; col <= row; col++) {
        System.out.print("* ");
    }
    System.out.println();
}
```

```
*
* *
* * *
* * * *
* * * * *
```

### Example: 2D array

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

for (int row = 0; row < matrix.length; row++) {
    for (int col = 0; col < matrix[row].length; col++) {
        System.out.print(matrix[row][col] + " ");
    }
    System.out.println();
}

// Same thing with for-each
for (int[] row : matrix) {
    for (int value : row) {
        System.out.print(value + " ");
    }
    System.out.println();
}
```

### Labeled `break` and `continue`

A plain `break` only exits the **innermost** loop. Use a label to exit the outer one.

```java
outer:
for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 5; j++) {
        if (i * j == 6) {
            System.out.println("Found at " + i + "," + j);
            break outer;            // exits BOTH loops
        }
    }
}
```

```java
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) continue outer; // skips to next i
        System.out.println(i + "," + j);
    }
}
```

### Best practices for nested loops

- **Watch the complexity.** Two nested loops over `n` items is O(n²); three is O(n³). Doubling the data can quadruple (or octuple) the time.
- **Limit nesting to 2-3 levels.** Deeper nesting is hard to read. Extract the inner loop into a method:

```java
// Harder to read
for (...) { for (...) { for (...) { ... } } }

// Better
for (Order order : orders) {
    processItems(order.getItems());
}
```

- Use **distinct variable names** (`row`/`col`, `i`/`j`). Never reuse the same name in an inner loop (compile error).
- Move work that doesn't depend on the inner loop **outside** of it:

```java
// BAD: recomputes the same value every inner iteration
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        int base = expensiveCalculation(i);   // only depends on i
        total += base + j;
    }
}

// GOOD
for (int i = 0; i < n; i++) {
    int base = expensiveCalculation(i);
    for (int j = 0; j < n; j++) {
        total += base + j;
    }
}
```

- Use labels sparingly. If you need one, consider whether a method with `return` is clearer.

---

## 6. Loop Control Statements

| Statement | Effect |
|-----------|--------|
| `break` | Exits the nearest loop (or the labeled one) immediately |
| `continue` | Skips the rest of this iteration and goes to the next |
| `return` | Exits the whole method (and so the loop) |

```java
for (int i = 1; i <= 10; i++) {
    if (i == 3) continue;     // skip 3
    if (i == 8) break;        // stop at 8
    System.out.print(i + " ");
}
// Output: 1 2 4 5 6 7
```

**Tip:** Use `continue` for early "skip" checks to reduce nesting:

```java
// Nested, harder to read
for (User u : users) {
    if (u.isActive()) {
        if (u.hasEmail()) {
            send(u);
        }
    }
}

// Flatter, easier to read
for (User u : users) {
    if (!u.isActive()) continue;
    if (!u.hasEmail()) continue;
    send(u);
}
```

---

## 7. Choosing the Right Loop

```
Need the index, or know the count?         -> for
Visit every element, no index needed?      -> for-each
Repeat while something is true (0+ times)? -> while
Must run at least once?                    -> do-while
Working with grids / combinations?         -> nested loops
Transforming or filtering data?            -> Streams (see below)
```

---

## 8. Common Mistakes and How to Avoid Them

### 1. Infinite loops

```java
int i = 0;
while (i < 5) {
    System.out.println(i);
    // forgot i++  -> runs forever
}
```

### 2. Off-by-one errors

```java
int[] a = new int[5];
for (int i = 0; i <= a.length; i++) {   // BAD: i reaches 5 -> exception
    a[i] = i;
}
for (int i = 0; i < a.length; i++) {    // GOOD
    a[i] = i;
}
```

### 3. Stray semicolon after the `for`/`while`

```java
for (int i = 0; i < 3; i++);   // empty loop body!
{
    System.out.println("runs only once");
}
```

### 4. Missing braces

```java
for (int i = 0; i < 3; i++)
    System.out.println("loop");
    System.out.println("NOT in the loop");  // misleading indentation
```

**Always use braces**, even for one-line bodies.

### 5. Comparing strings or objects with `==` in conditions

```java
while (!input.equals("quit")) { ... }   // GOOD
while (input != "quit") { ... }         // BAD: compares references
```

### 6. Integer overflow in the loop variable

```java
for (byte b = 0; b < 200; b++) { ... }  // byte max is 127 -> infinite loop
```

---

## 9. Performance Tips

- **Cache expensive calls** used in the condition:

```java
// May recompute each iteration if the call is expensive
for (int i = 0; i < expensiveSize(); i++) { ... }

// Better
int size = expensiveSize();
for (int i = 0; i < size; i++) { ... }
```

(For `array.length` this is not needed: the JIT handles it.)

- **Avoid creating objects inside hot loops** (e.g., `new String`, `new StringBuilder`) when you can reuse them.
- **Use `StringBuilder`** for string concatenation in loops:

```java
// BAD: creates a new String every iteration
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;
}

// GOOD
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

- **Don't optimize prematurely.** Write clear code first, measure, then optimize.

---

## 10. Modern Alternatives: Streams (Java 8+)

For filtering, mapping, and summing, streams are often more readable than loops:

```java
int[] numbers = {1, 2, 3, 4, 5, 6};

// Loop
int sum = 0;
for (int n : numbers) {
    if (n % 2 == 0) sum += n * n;
}

// Stream
int sum2 = Arrays.stream(numbers)
                 .filter(n -> n % 2 == 0)
                 .map(n -> n * n)
                 .sum();
```

Counting loop with streams:

```java
IntStream.range(0, 5).forEach(i -> System.out.println(i));
```

**Guideline:** Use loops when you need `break`/`continue`, mutate local state, or want maximum clarity for simple cases. Use streams for declarative data pipelines. Don't force streams into everything.

---

## 11. Other Useful Notes

### `var` in loops (Java 10+)

```java
for (var item : items) { ... }
for (var i = 0; i < 10; i++) { ... }
```

### Loop variable scope

```java
for (int i = 0; i < 3; i++) { }
// System.out.println(i);   // compile error: i is out of scope
```

### Iterating in reverse

```java
int[] data = {1, 2, 3, 4};

for (int i = data.length - 1; i >= 0; i--) {
    System.out.println(data[i]);
}
```

### Infinite `for`

```java
for (;;) {
    // same as while (true)
}
```

### Iterating a `String`

```java
String text = "Java";
for (char c : text.toCharArray()) {
    System.out.println(c);
}
```

### Debugging loops

- Print the loop variable and key values to see what is happening.
- Use your IDE's debugger with a conditional breakpoint (e.g., `i == 50`).
- Check boundary cases: empty array, one element, maximum size.

---

## 12. Quick Best Practices Checklist

- [ ] Use for-each when you don't need the index
- [ ] Use classic `for` when you need the index or to modify array elements
- [ ] Use `while` when the iteration count is unknown
- [ ] Use `do-while` only when the body must run at least once
- [ ] Always use braces `{}`
- [ ] Use `<` with `length`/`size()` to avoid off-by-one errors
- [ ] Make sure the loop condition will eventually become `false`
- [ ] Limit nesting to 2-3 levels; extract methods
- [ ] Move invariant work out of inner loops
- [ ] Use `StringBuilder` for string building in loops
- [ ] Use meaningful variable names
- [ ] Prefer `break`/`continue`/`return` to simplify logic, but use labels sparingly
- [ ] Consider streams for data transformations

---

## 13. Practice Exercises

1. Print all even numbers from 1 to 50 using a `for` loop.
2. Sum all elements of an `int[]` using for-each.
3. Keep asking the user for a password until it is at least 8 characters (use `do-while`).
4. Print a number pyramid with nested loops:
   ```
       1
      1 2
     1 2 3
    ```
5. Find the first pair `(i, j)` in a 2D array whose sum is 10, and stop both loops using a label.
6. Reverse a string using a loop and `StringBuilder`.
7. Print the prime numbers up to 100 using nested loops.

---

*Happy coding!*
