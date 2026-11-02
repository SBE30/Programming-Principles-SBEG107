# Java Practice: 30 Problems

**Topics:** Arrays, 2D Arrays, ArrayLists, Methods, Stack and Heap

**How to use this file:** try each problem on your own first, then read the *Expected Output* and *Solution* under it.

**Problem types**
- **Coding:** write the code yourself.
- **Tracing:** read the code and predict what it prints.
- **Debugging:** find the bug, then fix it.

**Assumptions:** every snippet has `import java.util.*;` at the top, and statements that are not inside a method are written inside `main`. All outputs were verified by running the code on Java 21.

---

## Index

### Part A: Arrays
1. [Problem 1: Array Basics (Tracing)](#problem-1-array-basics-tracing)
2. [Problem 2: Index of the Maximum (Coding)](#problem-2-index-of-the-maximum-coding)
3. [Problem 3: Sum Crash (Debugging)](#problem-3-sum-crash-debugging)
4. [Problem 4: Reverse in Place (Coding)](#problem-4-reverse-in-place-coding)
5. [Problem 5: Copy or Alias (Tracing)](#problem-5-copy-or-alias-tracing)
6. [Problem 6: The Backup That Changes (Debugging)](#problem-6-the-backup-that-changes-debugging)
7. [Problem 7: Rotate Left (Coding)](#problem-7-rotate-left-coding)

### Part B: 2D Arrays
8. [Problem 8: Filling a Matrix (Tracing)](#problem-8-filling-a-matrix-tracing)
9. [Problem 9: Row and Column Sums (Coding)](#problem-9-row-and-column-sums-coding)
10. [Problem 10: Broken Transpose (Debugging)](#problem-10-broken-transpose-debugging)
11. [Problem 11: Jagged Array (Tracing)](#problem-11-jagged-array-tracing)
12. [Problem 12: Diagonal Sums (Coding)](#problem-12-diagonal-sums-coding)
13. [Problem 13: The Null Row (Debugging)](#problem-13-the-null-row-debugging)
14. [Problem 14: Shared Rows (Tracing)](#problem-14-shared-rows-tracing)

### Part C: ArrayLists
15. [Problem 15: List Operations (Tracing)](#problem-15-list-operations-tracing)
16. [Problem 16: Remove the Evens (Coding)](#problem-16-remove-the-evens-coding)
17. [Problem 17: Remove by Value (Debugging)](#problem-17-remove-by-value-debugging)
18. [Problem 18: Removing While Looping (Debugging)](#problem-18-removing-while-looping-debugging)
19. [Problem 19: Unique Elements (Coding)](#problem-19-unique-elements-coding)
20. [Problem 20: Boxed Integers (Tracing)](#problem-20-boxed-integers-tracing)
21. [Problem 21: Triangle Table (Coding)](#problem-21-triangle-table-coding)

### Part D: Methods
22. [Problem 22: Pass by Value (Tracing)](#problem-22-pass-by-value-tracing)
23. [Problem 23: Overloaded Sum (Coding)](#problem-23-overloaded-sum-coding)
24. [Problem 24: The Swap That Does Nothing (Debugging)](#problem-24-the-swap-that-does-nothing-debugging)
25. [Problem 25: Missing Return (Debugging)](#problem-25-missing-return-debugging)
26. [Problem 26: Countdown Recursion (Tracing)](#problem-26-countdown-recursion-tracing)

### Part E: Stack and Heap
27. [Problem 27: Reassign vs Mutate (Tracing)](#problem-27-reassign-vs-mutate-tracing)
28. [Problem 28: Endless Recursion (Debugging)](#problem-28-endless-recursion-debugging)
29. [Problem 29: Return a New Array (Coding)](#problem-29-return-a-new-array-coding)
30. [Problem 30: Array of Objects (Tracing)](#problem-30-array-of-objects-tracing)

### Summary by type

| Type | Problems |
|---|---|
| Coding (10) | 2, 4, 7, 9, 12, 16, 19, 21, 23, 29 |
| Tracing (11) | 1, 5, 8, 11, 14, 15, 20, 22, 26, 27, 30 |
| Debugging (9) | 3, 6, 10, 13, 17, 18, 24, 25, 28 |

---

# Part A: Arrays

---

## Problem 1: Array Basics (Tracing)

What does this code print?

```java
int[] a = new int[5];
for (int i = 0; i < a.length; i++) {
    a[i] = i * 2;
}
a[2] = a[1] + a[3];
System.out.println(Arrays.toString(a));
System.out.println(a[a.length - 1]);
```

#### Expected Output

```
[0, 2, 8, 6, 8]
8
```

#### Solution

1. After the loop: `a = [0, 2, 4, 6, 8]`.
2. `a[2] = a[1] + a[3]` is `2 + 6 = 8`, so `a = [0, 2, 8, 6, 8]`.
3. `a[a.length - 1]` is `a[4]`, which is `8`.

---

## Problem 2: Index of the Maximum (Coding)

Write a method `static int findMax(int[] arr)` that returns the **index** of the largest element. If the maximum appears more than once, return the first index. Test it with `{4, 9, 2, 9, 7}`.

#### Expected Output

```
Max = 9 at index 1
```

#### Solution

```java
public class Main {
    static int findMax(int[] arr) {
        int best = 0;                        // assume first element is the max
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[best]) {        // strictly greater keeps the FIRST max
                best = i;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] d = {4, 9, 2, 9, 7};
        int i = findMax(d);
        System.out.println("Max = " + d[i] + " at index " + i);
    }
}
```

Using `>` (not `>=`) means a later equal value never replaces the first one.

---

## Problem 3: Sum Crash (Debugging)

This program should print the sum of the array (`24`), but it crashes. Find and fix the bug.

```java
int[] nums = {3, 5, 7, 9};
int sum = 0;
for (int i = 0; i <= nums.length; i++) {
    sum += nums[i];
}
System.out.println(sum);
```

#### Expected Output (after the fix)

```
24
```

The buggy version throws: `java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4`

#### Solution

**Bug:** off-by-one. Valid indexes are `0` to `length - 1`, but the condition `i <= nums.length` lets `i` reach `4`.

```java
for (int i = 0; i < nums.length; i++) {   // < instead of <=
    sum += nums[i];
}
```

---

## Problem 4: Reverse in Place (Coding)

Write a method `static void reverse(int[] arr)` that reverses the array **in place** (do not create a second array). Test with `{1, 2, 3, 4, 5}`.

#### Expected Output

```
[5, 4, 3, 2, 1]
```

#### Solution

```java
static void reverse(int[] arr) {
    for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

public static void main(String[] args) {
    int[] a = {1, 2, 3, 4, 5};
    reverse(a);
    System.out.println(Arrays.toString(a));
}
```

Two indexes start at both ends and swap while moving toward the middle. The loop stops when `i >= j`. No return value is needed because the method changes the heap array that the caller also references.

---

## Problem 5: Copy or Alias (Tracing)

What does this code print?

```java
int[] x = {1, 2, 3};
int[] y = x;
int[] z = x.clone();
y[0] = 10;
z[1] = 20;
System.out.println(Arrays.toString(x));
System.out.println(Arrays.toString(y));
System.out.println(Arrays.toString(z));
System.out.println(x == y);
System.out.println(x == z);
```

#### Expected Output

```
[10, 2, 3]
[10, 2, 3]
[1, 20, 3]
true
false
```

#### Solution

```
STACK                  HEAP
x: 0x1A ──┐
          ├──────►  [10, 2, 3]     (one array, two references)
y: 0x1A ──┘

z: 0x2B ─────────►  [1, 20, 3]     (separate copy made by clone())
```

- `y = x` copies the **reference**, so `x` and `y` are the same array. Changing `y[0]` changes what `x` sees.
- `z = x.clone()` creates a **new** array on the heap, so `z[1] = 20` does not affect `x`.
- `==` on arrays compares references (addresses), so `x == y` is `true` and `x == z` is `false`.

---

## Problem 6: The Backup That Changes (Debugging)

The goal is to keep a backup of the original values. After changing `original[0]`, the backup should still be `[5, 6, 7]`, but it is not.

```java
int[] original = {5, 6, 7};
int[] backup = original;
original[0] = 0;
System.out.println("Backup: " + Arrays.toString(backup));
```

Actual (buggy) output: `Backup: [0, 6, 7]`

#### Expected Output (after the fix)

```
Backup: [5, 6, 7]
```

#### Solution

**Bug:** `backup = original` copies only the reference, so both variables point to the same heap array.

**Fix:** create a real copy.

```java
int[] original = {5, 6, 7};
int[] backup = original.clone();          // or Arrays.copyOf(original, original.length)
original[0] = 0;
System.out.println("Backup: " + Arrays.toString(backup));
```

---

## Problem 7: Rotate Left (Coding)

Write a method `static void rotateLeft(int[] arr)` that moves every element one position to the left, and the first element goes to the end. Test with `{1, 2, 3, 4, 5}`.

#### Expected Output

```
[2, 3, 4, 5, 1]
```

#### Solution

```java
static void rotateLeft(int[] arr) {
    int first = arr[0];                       // save the first element
    for (int i = 0; i < arr.length - 1; i++) {
        arr[i] = arr[i + 1];                  // shift left
    }
    arr[arr.length - 1] = first;              // put the saved value at the end
}

public static void main(String[] args) {
    int[] a = {1, 2, 3, 4, 5};
    rotateLeft(a);
    System.out.println(Arrays.toString(a));
}
```

The loop stops at `length - 1` because `arr[i + 1]` must stay inside the array. The saved first element prevents it from being overwritten.

---

# Part B: 2D Arrays

---

## Problem 8: Filling a Matrix (Tracing)

What does this code print?

```java
int[][] m = new int[3][3];
for (int r = 0; r < 3; r++) {
    for (int c = 0; c < 3; c++) {
        m[r][c] = r * 3 + c;
    }
}
System.out.println(m[1][2]);
System.out.println(m[2][0]);
System.out.println(m.length + " " + m[0].length);
```

#### Expected Output

```
5
6
3 3
```

#### Solution

The matrix is filled row by row:

```
        c=0  c=1  c=2
r=0  [   0    1    2 ]
r=1  [   3    4    5 ]
r=2  [   6    7    8 ]
```

- `m[1][2]` is row 1, column 2, which is `1*3 + 2 = 5`.
- `m[2][0]` is `2*3 + 0 = 6`.
- `m.length` is the number of rows (`3`) and `m[0].length` is the number of columns in row 0 (`3`).

---

## Problem 9: Row and Column Sums (Coding)

Given `int[][] m = {{1, 2, 3}, {4, 5, 6}};`, print the sum of every row, then the sum of every column.

#### Expected Output

```
Row 0: 6
Row 1: 15
Col 0: 5
Col 1: 7
Col 2: 9
```

#### Solution

```java
int[][] m = {{1, 2, 3}, {4, 5, 6}};

for (int r = 0; r < m.length; r++) {
    int sum = 0;
    for (int c = 0; c < m[r].length; c++) {
        sum += m[r][c];
    }
    System.out.println("Row " + r + ": " + sum);
}

for (int c = 0; c < m[0].length; c++) {
    int sum = 0;
    for (int r = 0; r < m.length; r++) {
        sum += m[r][c];
    }
    System.out.println("Col " + c + ": " + sum);
}
```

For row sums the outer loop walks rows. For column sums the loops are swapped: the outer loop walks columns and the inner loop walks down the rows.

---

## Problem 10: Broken Transpose (Debugging)

This code should build the transpose of `m` (rows become columns), but it crashes.

```java
int[][] m = {{1, 2, 3},
             {4, 5, 6}};
int[][] t = new int[2][3];
for (int r = 0; r < m.length; r++) {
    for (int c = 0; c < m[0].length; c++) {
        t[c][r] = m[r][c];
    }
}
System.out.println(Arrays.deepToString(t));
```

The buggy version throws: `java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2`

#### Expected Output (after the fix)

```
[[1, 4], [2, 5], [3, 6]]
```

#### Solution

**Bug:** `m` is 2×3, so its transpose must be **3×2**. The code created `t` as 2×3, so `t[2][...]` (when `c = 2`) does not exist.

```java
int[][] t = new int[m[0].length][m.length];   // columns x rows
for (int r = 0; r < m.length; r++) {
    for (int c = 0; c < m[0].length; c++) {
        t[c][r] = m[r][c];
    }
}
System.out.println(Arrays.deepToString(t));
```

---

## Problem 11: Jagged Array (Tracing)

What does this code print?

```java
int[][] j = new int[3][];
j[0] = new int[]{1};
j[1] = new int[]{2, 3};
j[2] = new int[]{4, 5, 6};

int total = 0;
for (int[] row : j) {
    total += row.length;
}
System.out.println(total);
System.out.println(j[2][1]);
System.out.println(j[1].length);
```

#### Expected Output

```
6
5
2
```

#### Solution

```
STACK            HEAP
j: 0x10 ──────► ┌────────┐
                │ 0x20 ──┼──► [1]
                │ 0x30 ──┼──► [2, 3]
                │ 0x40 ──┼──► [4, 5, 6]
                └────────┘
```

- Row lengths are 1, 2 and 3, so `total = 6`.
- `j[2][1]` is the element at index 1 of `[4, 5, 6]`, which is `5`.
- `j[1].length` is the length of `[2, 3]`, which is `2`.

---

## Problem 12: Diagonal Sums (Coding)

Given the square matrix below, print the sum of the main diagonal (top-left to bottom-right) and the sum of the anti-diagonal (top-right to bottom-left).

```java
int[][] m = {{1, 2, 3},
             {4, 5, 6},
             {7, 8, 9}};
```

#### Expected Output

```
Main: 15
Anti: 15
```

#### Solution

```java
int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
int main = 0, anti = 0;

for (int i = 0; i < m.length; i++) {
    main += m[i][i];                    // (0,0) (1,1) (2,2) -> 1 + 5 + 9
    anti += m[i][m.length - 1 - i];     // (0,2) (1,1) (2,0) -> 3 + 5 + 7
}

System.out.println("Main: " + main);
System.out.println("Anti: " + anti);
```

One loop is enough because each diagonal has exactly one element per row.

---

## Problem 13: The Null Row (Debugging)

This code should print the length of every row, but it crashes in the middle.

```java
int[][] data = new int[3][];
data[0] = new int[]{1, 2};
data[2] = new int[]{5};

for (int r = 0; r < data.length; r++) {
    System.out.println(data[r].length);
}
```

Actual (buggy) behavior: prints `2`, then throws `NullPointerException` at row 1.

#### Expected Output (after the fix)

```
2
Row 1 is null
1
```

#### Solution

**Bug:** `new int[3][]` creates only the outer array. Rows that were never assigned (`data[1]`) are `null`, and calling `.length` on `null` throws `NullPointerException`.

**Fix:** check for `null` before using a row (or create every row).

```java
for (int r = 0; r < data.length; r++) {
    if (data[r] == null) {
        System.out.println("Row " + r + " is null");
    } else {
        System.out.println(data[r].length);
    }
}
```

---

## Problem 14: Shared Rows (Tracing)

What does this code print?

```java
int[] row = {1, 2};
int[][] g = {row, row};
g[0][0] = 99;
System.out.println(g[1][0]);
System.out.println(Arrays.deepToString(g));
```

#### Expected Output

```
99
[[99, 2], [99, 2]]
```

#### Solution

Both entries of `g` hold the **same reference** as `row`, so there is only one inner array on the heap.

```
STACK                    HEAP
row: 0x20 ──────────┐
                    ├──►  [99, 2]
g:   0x10 ──► [0x20, 0x20]
                 │    │
                 └────┘  (both slots point to the same array)
```

Changing `g[0][0]` changes the shared array, so `g[1][0]` also shows `99`.

---

# Part C: ArrayLists

---

## Problem 15: List Operations (Tracing)

What does this code print?

```java
ArrayList<Integer> list = new ArrayList<>();
list.add(10);
list.add(20);
list.add(30);
list.add(1, 15);
list.remove(2);
list.set(0, 5);
System.out.println(list);
System.out.println(list.size());
```

#### Expected Output

```
[5, 15, 30]
3
```

#### Solution

Step by step:

| Statement | List after it |
|---|---|
| `add(10)`, `add(20)`, `add(30)` | `[10, 20, 30]` |
| `add(1, 15)` (insert at index 1) | `[10, 15, 20, 30]` |
| `remove(2)` (remove at **index** 2, which is `20`) | `[10, 15, 30]` |
| `set(0, 5)` (replace index 0) | `[5, 15, 30]` |

`size()` is `3`.

---

## Problem 16: Remove the Evens (Coding)

Given an `ArrayList<Integer>` containing `1, 2, 3, 4, 5, 6`, remove every even number and print the list.

#### Expected Output

```
[1, 3, 5]
```

#### Solution

**Option 1: loop backwards** (removing shifts later elements left, so going backwards avoids skipping any):

```java
ArrayList<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
for (int i = nums.size() - 1; i >= 0; i--) {
    if (nums.get(i) % 2 == 0) {
        nums.remove(i);                // remove by index
    }
}
System.out.println(nums);
```

**Option 2: `removeIf`** (shortest):

```java
nums.removeIf(n -> n % 2 == 0);
System.out.println(nums);
```

---

## Problem 17: Remove by Value (Debugging)

The programmer wants to remove the **value** `10` from the list, but the program crashes.

```java
ArrayList<Integer> list = new ArrayList<>(List.of(10, 20, 30));
list.remove(10);
System.out.println(list);
```

The buggy version throws: `java.lang.IndexOutOfBoundsException: Index 10 out of bounds for length 3`

#### Expected Output (after the fix)

```
[20, 30]
```

#### Solution

**Bug:** `ArrayList<Integer>` has two overloads, `remove(int index)` and `remove(Object o)`. Passing a plain `int` literal picks the **index** version, so Java tried to remove index `10`.

**Fix:** pass an `Integer` object so the value version is used.

```java
list.remove(Integer.valueOf(10));
System.out.println(list);
```

---

## Problem 18: Removing While Looping (Debugging)

This code should remove every name that starts with `"S"`, but it crashes.

```java
ArrayList<String> names = new ArrayList<>(List.of("Ali", "Sara", "Omar", "Sami"));
for (String n : names) {
    if (n.startsWith("S")) {
        names.remove(n);
    }
}
System.out.println(names);
```

The buggy version throws: `java.util.ConcurrentModificationException`

#### Expected Output (after the fix)

```
[Ali, Omar]
```

#### Solution

**Bug:** a for-each loop uses an iterator that tracks changes to the list. Calling `names.remove(...)` directly changes the list behind the iterator's back, so the next step of the loop throws `ConcurrentModificationException`.

**Fix 1:** `removeIf`

```java
names.removeIf(n -> n.startsWith("S"));
```

**Fix 2:** use the iterator's own `remove()`

```java
Iterator<String> it = names.iterator();
while (it.hasNext()) {
    if (it.next().startsWith("S")) {
        it.remove();
    }
}
```

---

## Problem 19: Unique Elements (Coding)

Write a method `static ArrayList<Integer> unique(int[] arr)` that returns a new list containing each value only once, in the order it first appears. Test with `{3, 1, 3, 2, 1, 4}`.

#### Expected Output

```
[3, 1, 2, 4]
```

#### Solution

```java
static ArrayList<Integer> unique(int[] arr) {
    ArrayList<Integer> out = new ArrayList<>();
    for (int n : arr) {
        if (!out.contains(n)) {      // add only if not already present
            out.add(n);
        }
    }
    return out;
}

public static void main(String[] args) {
    System.out.println(unique(new int[]{3, 1, 3, 2, 1, 4}));
}
```

`contains` searches the list from the start, which is fine for small inputs. The method returns a reference to a list created on the heap, so it stays alive after the method's stack frame is gone.

---

## Problem 20: Boxed Integers (Tracing)

What does this code print?

```java
ArrayList<Integer> a = new ArrayList<>();
a.add(127);
a.add(127);
a.add(1000);
a.add(1000);
System.out.println(a.get(0) == a.get(1));
System.out.println(a.get(2) == a.get(3));
System.out.println(a.get(2).equals(a.get(3)));
```

#### Expected Output

```
true
false
true
```

#### Solution

An `ArrayList` stores `Integer` **objects**, so each `int` is boxed automatically. `Integer` objects for values from **-128 to 127** are cached and reused, so both `127` entries are the very same object. A value such as `1000` creates a **new object** each time.

```
Index 0 ──► Integer(127) ◄── Index 1        (same cached object)
Index 2 ──► Integer(1000)                    (two different objects
Index 3 ──► Integer(1000)                     with equal values)
```

- `==` compares references: `true` for 127 (same object), `false` for 1000 (different objects).
- `.equals()` compares values: `true`.

**Rule:** always compare `Integer` objects with `.equals()`, not `==`.

---

## Problem 21: Triangle Table (Coding)

Using an `ArrayList<ArrayList<Integer>>`, build a table where row `i` (starting at 1) contains `i` numbers: `i*1, i*2, ..., i*i`. Build 3 rows and print the table.

#### Expected Output

```
[[1], [2, 4], [3, 6, 9]]
```

#### Solution

```java
ArrayList<ArrayList<Integer>> table = new ArrayList<>();

for (int i = 1; i <= 3; i++) {
    ArrayList<Integer> row = new ArrayList<>();   // a NEW list for every row
    for (int j = 1; j <= i; j++) {
        row.add(i * j);
    }
    table.add(row);
}

System.out.println(table);
```

Creating `row` **inside** the outer loop is important. If it were created once outside the loop, every entry in `table` would be the same list object.

---

# Part D: Methods

---

## Problem 22: Pass by Value (Tracing)

What does this code print?

```java
static void change(int n, int[] arr) {
    n = n + 10;
    arr[0] = arr[0] + 10;
}

public static void main(String[] args) {
    int n = 1;
    int[] arr = {1, 2};
    change(n, arr);
    System.out.println(n);
    System.out.println(arr[0]);
}
```

#### Expected Output

```
1
11
```

#### Solution

Java always passes **a copy of the value**.

- `n` is a primitive, so the method receives a copy of the number. Changing it inside `change` does not affect `main`'s `n`, which stays `1`.
- `arr` is a reference, so the method receives a copy of the **address**. Both addresses lead to the same heap array, so `arr[0] = arr[0] + 10` is visible to `main`, and `arr[0]` becomes `11`.

```
STACK: main            STACK: change          HEAP
n:   1                 n:   11 (copy)
arr: 0x1A ──────┐
                ├────────────────────────►  [11, 2]
                │      arr: 0x1A (copy) ──┘
```

---

## Problem 23: Overloaded Sum (Coding)

Write three overloaded methods named `sum`:
1. `sum(int a, int b)`
2. `sum(int a, int b, int c)`
3. `sum(int[] arr)`

Then print `sum(2, 3)`, `sum(2, 3, 4)` and `sum(new int[]{1, 2, 3, 4})`.

#### Expected Output

```
5
9
10
```

#### Solution

```java
static int sum(int a, int b) {
    return a + b;
}

static int sum(int a, int b, int c) {
    return a + b + c;
}

static int sum(int[] arr) {
    int total = 0;
    for (int n : arr) {
        total += n;
    }
    return total;
}

public static void main(String[] args) {
    System.out.println(sum(2, 3));
    System.out.println(sum(2, 3, 4));
    System.out.println(sum(new int[]{1, 2, 3, 4}));
}
```

Overloading means the same method name with different **parameter lists** (number or types of parameters). The return type alone cannot distinguish overloads.

---

## Problem 24: The Swap That Does Nothing (Debugging)

The method `swap` is supposed to exchange two numbers, but `x` and `y` stay unchanged.

```java
static void swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

public static void main(String[] args) {
    int x = 1, y = 2;
    swap(x, y);
    System.out.println(x + " " + y);
}
```

Actual (buggy) output: `1 2`

#### Expected Output (after the fix)

```
[2, 1]
```

#### Solution

**Bug:** `a` and `b` are **copies** of `x` and `y`. Swapping the copies leaves the originals untouched, and the copies disappear when the method's stack frame is removed.

**Fix:** pass an array (a reference) and swap the elements inside it.

```java
static void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}

public static void main(String[] args) {
    int[] arr = {1, 2};
    swap(arr, 0, 1);
    System.out.println(Arrays.toString(arr));
}
```

The method now changes the heap array, which the caller can see.

---

## Problem 25: Missing Return (Debugging)

This method should return the index of `target` in the array, or `-1` if it is not found, but it does not compile.

```java
static int findIndex(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;
        }
    }
}
```

Compiler error: `missing return statement`

#### Expected Output (after the fix)

With `int[] d = {4, 8, 15};`, calling `findIndex(d, 15)` and then `findIndex(d, 99)`:

```
2
-1
```

#### Solution

**Bug:** if the loop finishes without finding the target, the method reaches its end without returning a value. A method with a non-`void` return type must return on **every** path.

```java
static int findIndex(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;
        }
    }
    return -1;      // not found
}

public static void main(String[] args) {
    int[] d = {4, 8, 15};
    System.out.println(findIndex(d, 15));
    System.out.println(findIndex(d, 99));
}
```

---

## Problem 26: Countdown Recursion (Tracing)

What does this code print for `countdown(3)`?

```java
static void countdown(int n) {
    if (n == 0) {
        System.out.println("Liftoff");
        return;
    }
    System.out.println("Down " + n);
    countdown(n - 1);
    System.out.println("Up " + n);
}
```

#### Expected Output

```
Down 3
Down 2
Down 1
Liftoff
Up 1
Up 2
Up 3
```

#### Solution

Each call creates its own **stack frame** with its own `n`. The frames pile up on the way down, and the code *after* the recursive call runs only when each frame becomes the top of the stack again.

```
Calling down:                 Returning up:

countdown(0)  ← prints Liftoff, returns
countdown(1)  ← prints "Up 1"
countdown(2)  ← prints "Up 2"
countdown(3)  ← prints "Up 3"
main
```

The "Down" lines print before each deeper call, and the "Up" lines print in reverse order as the frames are popped.

---

# Part E: Stack and Heap

---

## Problem 27: Reassign vs Mutate (Tracing)

What does this code print?

```java
static void reassign(int[] arr) {
    arr = new int[]{9, 9, 9};
    arr[0] = 7;
}

static void mutate(int[] arr) {
    arr[0] = 7;
}

public static void main(String[] args) {
    int[] a = {1, 2, 3};
    reassign(a);
    System.out.println(a[0]);
    mutate(a);
    System.out.println(a[0]);
}
```

#### Expected Output

```
1
7
```

#### Solution

**`reassign(a)`**: the parameter `arr` starts as a copy of the reference to `{1, 2, 3}`. The line `arr = new int[]{9, 9, 9}` makes the **local** reference point to a brand-new array. The change `arr[0] = 7` happens on that new array, which is discarded after the method ends. The caller's array is untouched, so `a[0]` is still `1`.

```
STACK: main        STACK: reassign        HEAP
a:   0x1A ───────────────────────────►  [1, 2, 3]
                   arr: 0x5C  ────────►  [7, 9, 9]   (garbage after return)
```

**`mutate(a)`**: `arr` still points to the caller's array, so `arr[0] = 7` changes the shared heap array. `a[0]` becomes `7`.

**Rule:** changing **what an object contains** is visible to the caller. Changing **which object a parameter refers to** is not.

---

## Problem 28: Endless Recursion (Debugging)

This method should return `1 + 2 + ... + n`, but calling `sumTo(5)` crashes.

```java
static int sumTo(int n) {
    return n + sumTo(n - 1);
}
```

The buggy version throws: `java.lang.StackOverflowError`

#### Expected Output (after the fix)

For `System.out.println(sumTo(5));`:

```
15
```

#### Solution

**Bug:** there is no **base case**, so the method keeps calling itself with `4, 3, 2, 1, 0, -1, ...` forever. Every call adds a stack frame, and the stack eventually runs out of space.

**Fix:** add a base case that stops the recursion.

```java
static int sumTo(int n) {
    if (n <= 0) {          // base case
        return 0;
    }
    return n + sumTo(n - 1);
}
```

`sumTo(5)` = `5 + 4 + 3 + 2 + 1 + 0` = `15`.

---

## Problem 29: Return a New Array (Coding)

Write a method `static int[] doubleAll(int[] arr)` that returns a **new** array in which every element is doubled. The original array must not change. In `main`, print the original, the new array, and whether they are the same object (`==`). Test with `{1, 2, 3}`.

#### Expected Output

```
[1, 2, 3]
[2, 4, 6]
false
```

#### Solution

```java
static int[] doubleAll(int[] arr) {
    int[] out = new int[arr.length];      // new array on the heap
    for (int i = 0; i < arr.length; i++) {
        out[i] = arr[i] * 2;
    }
    return out;                           // the reference is returned
}

public static void main(String[] args) {
    int[] orig = {1, 2, 3};
    int[] dbl = doubleAll(orig);
    System.out.println(Arrays.toString(orig));
    System.out.println(Arrays.toString(dbl));
    System.out.println(orig == dbl);
}
```

```
STACK (main)               HEAP
orig: 0x1A ──────────►  [1, 2, 3]
dbl:  0x2B ──────────►  [2, 4, 6]
```

The local variable `out` lives on the stack and disappears when `doubleAll` returns, but the array it pointed to lives on the heap, and `dbl` now references it, so it survives.

---

## Problem 30: Array of Objects (Tracing)

What does this code print? (`Box` is a small class with one `int` field.)

```java
class Box {
    int v;
    Box(int v) { this.v = v; }
}
```

```java
Box[] boxes = new Box[3];
boxes[0] = new Box(1);
boxes[1] = boxes[0];
boxes[1].v = 50;
System.out.println(boxes[0].v);
System.out.println(boxes[2] == null);
System.out.println(boxes[0] == boxes[1]);
boxes[2].v = 5;
```

#### Expected Output

```
50
true
true
```

The last line throws a `NullPointerException`, so the program stops with an error message after printing these three lines.

#### Solution

```
STACK                    HEAP
boxes: 0x10 ──────►  [ 0x20 ][ 0x20 ][ null ]
                        │       │
                        └───┬───┘
                            ▼
                         Box { v = 50 }
```

- `new Box[3]` creates an array of three **references**, all `null`. No `Box` objects exist yet.
- `boxes[0] = new Box(1)` creates one `Box` on the heap.
- `boxes[1] = boxes[0]` copies the reference, so both slots point to the **same** `Box`.
- `boxes[1].v = 50` changes that shared object, so `boxes[0].v` prints `50`.
- `boxes[2]` was never assigned, so `boxes[2] == null` is `true`.
- `boxes[0] == boxes[1]` compares references to the same object, so it is `true`.
- `boxes[2].v = 5` tries to follow a `null` reference, which throws `NullPointerException`.

**Fix** (if you wanted all three boxes to exist): create the object first.

```java
boxes[2] = new Box(0);
boxes[2].v = 5;
```

---

*End of problems.*