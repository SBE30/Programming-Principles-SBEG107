# Java Arrays, 2D Arrays, ArrayLists, Memory, and Methods

## 1. Stack vs. heap

| | **Stack** | **Heap** |
|---|---|---|
| Stores | Local variables, method parameters, and **references** (addresses) | All **objects**, including arrays and ArrayLists |
| Lifetime | Freed automatically when the method returns | Freed by the garbage collector when nothing references the object |
| Speed | Very fast | Slower |

**Key rule:** primitives (`int`, `double`, `boolean`, `char`...) declared as locals live directly on the stack. Arrays and objects always live on the heap, and the stack only holds a reference to them.

---

## 2. Arrays

An array is a fixed-size, ordered collection of elements of the same type, with indexes starting at 0.

```java
int[] nums = new int[5];              // 5 ints, all default to 0
int[] scores = {90, 85, 70};          // create and fill directly
int[] more = new int[]{1, 2, 3};      // equivalent long form

nums[0] = 10;                         // write
int x = scores[1];                    // read -> 85
int size = scores.length;             // .length (no parentheses!)

for (int i = 0; i < scores.length; i++) {
    System.out.println(scores[i]);
}
for (int s : scores) {                // for-each (read-only access to each value)
    System.out.println(s);
}
```

**Default values:** numbers → `0`, `boolean` → `false`, `char` → `'\u0000'`, objects (like `String`) → `null`.

### Memory layout

```java
int[] scores = {90, 85, 70};
```

```
STACK                      HEAP
┌──────────────┐          ┌────┬────┬────┐
│ scores: 0x1A │────────► │ 90 │ 85 │ 70 │   (int[] object, length = 3)
└──────────────┘          └────┴────┴────┘
                           [0]  [1]  [2]
```

The variable `scores` holds only the address. The actual data is on the heap.

### Copying pitfall

```java
int[] a = {1, 2, 3};
int[] b = a;          // copies the REFERENCE, not the data
b[0] = 99;
System.out.println(a[0]);   // 99 -- both point to the same array!

int[] c = a.clone();                       // real copy
int[] d = java.util.Arrays.copyOf(a, a.length);  // also a real copy
```

```
STACK                    HEAP
a: 0x1A ──┐
          ├────────►  [99, 2, 3]
b: 0x1A ──┘
```

### Array of objects

```java
String[] names = new String[3];   // [null, null, null]
names[0] = "Ali";
```

```
STACK              HEAP
names ──────►  [ ref ][ null ][ null ]
                 │
                 ▼
               "Ali"  (String object)
```

The array holds references, and each one points to a separate object on the heap.

### Exceptions to know
- `ArrayIndexOutOfBoundsException`: using an index `< 0` or `>= length`
- `NullPointerException`: using an array reference that is `null`

---

## 3. 2D arrays

Java has no true matrix. A 2D array is an **array of arrays**: the outer array holds references to inner arrays.

```java
int[][] grid = new int[3][4];     // 3 rows, 4 columns, all 0
int[][] m = {
    {1, 2, 3},
    {4, 5, 6}
};

m[1][2] = 60;                     // row 1, column 2
System.out.println(m.length);     // 2  (rows)
System.out.println(m[0].length);  // 3  (columns in row 0)

for (int r = 0; r < m.length; r++) {
    for (int c = 0; c < m[r].length; c++) {
        System.out.print(m[r][c] + " ");
    }
    System.out.println();
}
```

### Memory layout

```java
int[][] m = {{1,2,3},{4,5,6}};
```

```
STACK            HEAP
                 outer array
m: 0x10 ──────► ┌────────┐
                │ 0x20 ──┼──────► [1, 2, 3]
                │ 0x30 ──┼──────► [4, 5, 6]
                └────────┘
```

That makes 3 separate heap objects: 1 outer array and 2 row arrays.

### Jagged arrays
Because rows are independent arrays, they can have different lengths:

```java
int[][] jagged = new int[3][];    // only the outer array exists; rows are null
jagged[0] = new int[2];
jagged[1] = new int[5];
jagged[2] = new int[1];
```

---

## 4. ArrayList

`ArrayList` is a resizable list from `java.util`. It cannot hold primitives, so it uses wrapper classes (`Integer`, `Double`, `Character`, `Boolean`).

```java
import java.util.ArrayList;

ArrayList<Integer> list = new ArrayList<>();
ArrayList<String> names = new ArrayList<>();

names.add("Ali");              // append
names.add(0, "Sara");          // insert at index 0
names.get(1);                  // read -> "Ali"
names.set(1, "Omar");          // replace
names.remove(0);               // remove by index
names.remove("Omar");          // remove by value
names.size();                  // number of elements (not .length!)
names.contains("Ali");         // true/false
names.indexOf("Ali");          // index or -1
names.isEmpty();
names.clear();

for (String n : names) { System.out.println(n); }

list.add(5);                   // autoboxing: int -> Integer
int v = list.get(0);           // unboxing: Integer -> int
```

**Gotcha with `ArrayList<Integer>`:** `list.remove(1)` removes the element at **index** 1. To remove the **value** 1, use `list.remove(Integer.valueOf(1))`.

### Memory layout

```java
ArrayList<Integer> list = new ArrayList<>();
list.add(10); list.add(20);
```

```
STACK              HEAP
                   ArrayList object
list: 0x40 ─────► ┌─────────────────────┐
                  │ size = 2            │
                  │ elementData ────────┼──► [ ref ][ ref ][ null ]...  (internal Object[])
                  └─────────────────────┘      │       │
                                               ▼       ▼
                                        Integer(10) Integer(20)
```

Internally, an `ArrayList` is a wrapper around a regular array. When it fills up, Java creates a bigger array (about 1.5× larger), copies the elements over, and discards the old one. That is why it feels "dynamic."

### Array vs. ArrayList

| | Array | ArrayList |
|---|---|---|
| Size | Fixed | Grows/shrinks |
| Holds primitives | Yes | No (wrappers only) |
| Length | `arr.length` | `list.size()` |
| Access | `arr[i]` | `list.get(i)` |
| Speed | Slightly faster | Slight overhead |

---

## 5. Methods

### Syntax

```java
accessModifier [static] returnType methodName(parameterType param, ...) {
    // body
    return value;   // required unless returnType is void
}
```

```java
public class Demo {

    static int add(int a, int b) {          // returns an int
        return a + b;
    }

    static void printArray(int[] arr) {     // returns nothing
        for (int n : arr) System.out.print(n + " ");
    }

    static int[] makeArray(int size) {      // returns an array (a reference)
        return new int[size];
    }

    public static void main(String[] args) {
        int sum = add(3, 4);
        int[] data = makeArray(3);
        printArray(data);
    }
}
```

### Overloading
Same name, different parameter lists:

```java
static int max(int a, int b) { ... }
static double max(double a, double b) { ... }
static int max(int[] arr) { ... }
```

### Static vs. instance
- `static` methods belong to the class: `Demo.add(1, 2)`
- Instance methods belong to an object: `obj.doSomething()`

### How methods use the stack
Each call creates a **stack frame** holding its parameters and local variables. When the method returns, the frame is popped and its locals disappear.

```
main() frame           add() frame
┌───────────────┐      ┌─────────────┐
│ sum  = ?      │      │ a = 3       │
│ args = ...    │      │ b = 4       │
└───────────────┘      └─────────────┘
 (add() is on top; it is popped after returning 7)
```

### Java is always pass-by-value

This matters most when passing arrays and lists.

**Primitives:** the method gets a copy of the value, so the original is untouched.

```java
static void change(int x) { x = 100; }

int n = 5;
change(n);
System.out.println(n);   // still 5
```

**Arrays/objects:** the method gets a copy of the **reference**. Both references point to the same heap object, so changes to the contents are visible to the caller.

```java
static void modify(int[] arr) { arr[0] = 100; }

int[] a = {1, 2, 3};
modify(a);
System.out.println(a[0]);   // 100 -- contents changed
```

```
STACK (main)      STACK (modify)        HEAP
a:   0x1A ─────┐
               ├──────────────────►  [100, 2, 3]
arr: 0x1A ─────┘
```

But reassigning the parameter does **not** affect the caller:

```java
static void reassign(int[] arr) {
    arr = new int[]{9, 9, 9};   // only the local copy of the reference changes
}
int[] a = {1, 2, 3};
reassign(a);
System.out.println(a[0]);       // still 1
```

The same applies to `ArrayList` parameters:

```java
static void addItem(ArrayList<String> list) { list.add("new"); }  // caller sees it
```

---

## Quick summary

- **Primitive locals** live on the stack. **Arrays and ArrayLists** live on the heap, and the stack holds only a reference.
- **2D arrays** are arrays of references to row arrays, so rows can be jagged.
- **ArrayList** wraps an internal array and resizes itself, and it stores wrapper objects, not primitives.
- **Methods** get their own stack frame, and arguments are passed by value (for objects, the value is the reference).