# Java Errors and Exceptions: All Lectures and Tutorials

## Contents

- [The basics](#the-basics)
- [Lecture 1: Introduction to Programming (variables, names, data types)](#lecture-1-introduction-to-programming-variables-names-data-types)
- [Lecture 2: Math and Operators](#lecture-2-math-and-operators)
- [Lecture 3: Conditional Statements](#lecture-3-conditional-statements)
- [Lecture 4: Arrays and Loops](#lecture-4-arrays-and-loops)
- [Lecture 5: Methods](#lecture-5-methods)
- [Lecture 6: Introduction to OOP](#lecture-6-introduction-to-oop)
- [Lecture 7: Basic Concepts of OOP (classes, objects, constructors)](#lecture-7-basic-concepts-of-oop-classes-objects-constructors)
- [Lecture 8: Encapsulation and Inheritance](#lecture-8-encapsulation-and-inheritance)
- [Tutorial 1: Java Basics (strings, casting, printing, input)](#tutorial-1-java-basics-strings-casting-printing-input)
- [Tutorial 2: Conditional Statements and Enums](#tutorial-2-conditional-statements-and-enums)
- [Tutorial 3: Arrays and Loops](#tutorial-3-arrays-and-loops)
- [Tutorial 4: 2D Arrays, ArrayLists and Methods](#tutorial-4-2d-arrays-arraylists-and-methods)
- [Tutorial 5: Classes, Objects, this, static and Access Modifiers](#tutorial-5-classes-objects-this-static-and-access-modifiers)
- [Tutorial 6: The Four Pillars of OOP](#tutorial-6-the-four-pillars-of-oop)

---

## The basics

A **compilation error** is found by `javac` before the program runs. No class file is produced, and you cannot catch it. It is not an exception.

An **exception** or **error** is an object thrown while the program runs.

```
Throwable
├── Error                      (unchecked: serious JVM problems)
└── Exception                  (checked: must be caught or declared)
    └── RuntimeException       (unchecked: usually a bug in the code)
```

| Kind | Detected | Must catch or declare? | Example |
|---|---|---|---|
| Compilation error | Compile time | Not applicable | `cannot find symbol` |
| Checked exception | Run time | Yes (the compiler enforces it) | `IOException` |
| Unchecked exception | Run time | No | `NullPointerException` |
| Error | Run time | No, and you usually should not catch it | `OutOfMemoryError` |

---

## Lecture 1: Introduction to Programming (variables, names, data types)

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `cannot find symbol` | `int myVar = 1; myvar++;` | Names are case sensitive |
| `not a statement` / `';' expected` | `int 2value;` | A name cannot start with a digit |
| `<identifier> expected` / `not a statement` | `String class;` | Do not use reserved words |
| `illegal character` | `double total#;` | Use letters, digits, `_`, `$` |
| `';' expected` | `int x = 5` | Add `;` |
| `variable x is already defined` | `int x = 1; int x = 2;` | Declare once |
| `cannot assign a value to final variable` | `final int x = 1; x = 2;` | Do not reassign a `final` |
| `incompatible types` | `int age = "ten";` | Match the value to the type |
| `unclosed comment` | `/* note` | Close with `*/` |

### Runtime exceptions

None specific to this topic.

---

## Lecture 2: Math and Operators

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `incompatible types: possible lossy conversion` | `int x = 1.75 * 3;` | Cast: `(int) (1.75 * 3)` |
| `incompatible types: possible lossy conversion` | `float f = 19.99;` | Write `19.99f` |
| `bad operand types for binary operator` | `true + 1` | Use numeric operands |
| `variable might not have been initialized` | `int x; x++;` | Give `x` a value first |
| `unexpected type` | `5++;` | `++` and `--` need a variable |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `ArithmeticException: / by zero` | `17 / 0` or `17 % 0` | Check the divisor |

> `17.0 / 0` does not throw. It gives `Infinity`.

---

## Lecture 3: Conditional Statements

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `incompatible types` | `int x = 1; if (x = 5) {}` | Compare with `==` |
| `'else' without 'if'` | `if (a > b); x = 1; else x = 2;` | Remove the `;` after the condition |
| `')' expected` | `if (a > b {` | Close the parenthesis |
| `bad operand types for binary operator` | `if (1 < x < 5)` | Write `1 < x && x < 5` |
| `duplicate case label` | `case 1: ... case 1:` | Keep one |
| `constant expression required` | `case y:` where `y` is not final | Use a constant |
| `reached end of file while parsing` | Missing `}` | Close every block |

### Runtime exceptions

None specific to this topic.

> A missing `break` is not an error. Execution silently falls through to the next case.

---

## Lecture 4: Arrays and Loops

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `variable might not have been initialized` | `int[] a; a[0] = 1;` | Create it with `new` |
| `cannot find symbol` | Using `i` after `for (int i ...)` ends | Declare `i` before the loop |
| `break outside switch or loop` | `break;` outside them | Move it inside |
| `continue outside of loop` | `continue;` outside a loop | Move it inside |
| `unreachable statement` | `while (true) {} x = 1;` | Give the loop an exit |
| `incompatible types` | `for (String s : new int[3])` | Match the element type |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `ArrayIndexOutOfBoundsException` | `a[a.length]` or `a[-1]` | Use `i < a.length` |
| `NegativeArraySizeException` | `new int[-1]` | Use a size of 0 or more |
| `NullPointerException` | `int[] a = null; a[0] = 1;` | Create the array first |

---

## Lecture 5: Methods

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `cannot be applied to given types` | `void f(int a)` called as `f(1, 2)` | Match number, type and order |
| `missing return statement` | `int f(boolean b) { if (b) return 1; }` | Return on every path |
| `incompatible types: unexpected return value` | `void f() { return 1; }` | Change the return type |
| `non-static method cannot be referenced from a static context` | Calling `greet()` from `main` when not `static` | Create an object or make it `static` |
| `cannot find symbol` | Using a local variable outside its method or block | Return it or widen its scope |
| `illegal start of expression` | A method declared inside a method | Move it into the class |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `StackOverflowError` | Recursion with no base case | Add a base case that is reached |

---

## Lecture 6: Introduction to OOP

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `cannot find symbol` | `Car c = new Car();` with no `Car` class available | Create or import the class |
| `cannot find symbol` | `c.fly();` when `Car` has no `fly` | Define the member |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `NullPointerException` | `Car c = null; c.drive();` | Create the object with `new` |

> This lecture is mostly theory, so there is little that can fail.

---

## Lecture 7: Basic Concepts of OOP (classes, objects, constructors)

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `constructor Car in class Car cannot be applied to given types` | Only `Car(String c)` exists, but you call `new Car()` | Pass the argument or add `Car()` |
| `class Car is public, should be declared in a file named Car.java` | File name differs | Rename the file |
| `non-static variable cannot be referenced from a static context` | Using a field directly in `main` | Use `obj.field` |
| `cannot find symbol` | `Car c = new Car(); c.colour` when the field is `color` | Check spelling |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `NullPointerException` | `String name; ... name.length()` on an unset field | Set it in the constructor |

> A constructor with a return type, such as `void Car()`, compiles but is an ordinary method.

---

## Lecture 8: Encapsulation and Inheritance

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `color has private access in Car` | `myCar.color` from another class | Use a getter or setter |
| `cannot inherit from final A` | `class B extends A` where `A` is `final` | Remove `final` or use composition |
| `overridden method is final` | Overriding a `final` method | Do not override it |
| `attempting to assign weaker access privileges` | `public` method overridden without `public` | Keep the same or wider access |
| `method does not override or implement a method from a supertype` | `@Override` on a misspelled method | Match the parent signature |
| `'{' expected` | `class B extends A, C` | Extend one class only |
| `cannot be applied to given types` | Parent has only `Animal(String)`, child omits `super(name)` | Call `super(...)` |

### Runtime exceptions

None specific to this topic.

---

## Tutorial 1: Java Basics (strings, casting, printing, input)

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `cannot assign a value to final variable` | `final int DAYS = 7; DAYS = 8;` | Do not reassign |
| `incompatible types: possible lossy conversion` | `int x = 53; char a = x;` | Cast: `(char) x` |
| `cannot find symbol` | `Scanner` without the import | `import java.util.Scanner;` |
| `unclosed string literal` | `"Hello` | Close the quote |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `StringIndexOutOfBoundsException` | `"hello".charAt(5)` | Last index is `length() - 1` |
| `InputMismatchException` | `nextInt()` when the user types `abc` | Check with `hasNextInt()` |
| `NoSuchElementException` | `nextInt()` when no input is left | Check with `hasNext()` |
| `IllegalFormatConversionException` | `printf("%d", 2.5)` | Use `%f` for decimals |
| `MissingFormatArgumentException` | `printf("%d %d", 1)` | Give one argument per specifier |

> `nextLine()` right after `nextInt()` returns an empty string. No exception, but a common bug.

---

## Tutorial 2: Conditional Statements and Enums

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `duplicate case label` | Two `case` lines with the same value | Keep one |
| `incompatible types` | `switch` on an `int` with `case "a":` | Match the case type to the switch type |
| `enum classes may not be instantiated` | `new Color()` | Use `Color.RED` |
| `cannot assign a value to static final variable` | `Color.RED = null;` | Enum constants cannot change |
| `'{' expected` | `enum Color extends Base` | An enum cannot extend a class |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `IllegalArgumentException` | `Color.valueOf("red")` when the constant is `RED` | Match the name exactly |
| `NullPointerException` | `switch (c)` where `c` is `null` | Check for `null` first |

---

## Tutorial 3: Arrays and Loops

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `variable might not have been initialized` | Using an array before allocating it | `int[] a = new int[5];` |
| `incompatible types: possible lossy conversion` | `new int[2.5]` | The size must be an `int` |
| `';' expected` | `do { } while (x > 0)` | End with `;` |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `NegativeArraySizeException` | `new int[-5]` | Use a positive size |
| `ArrayIndexOutOfBoundsException` | `for (i = 0; i <= a.length; i++) a[i]` | Use `<`, not `<=` |
| `StackOverflowError` | The stack runs out of space | Limit recursion depth |
| `OutOfMemoryError` | The heap is full, e.g. `new int[Integer.MAX_VALUE]` | Allocate less |

---

## Tutorial 4: 2D Arrays, ArrayLists and Methods

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `method is already defined` | Two methods differing only in return type or `static` | Change the parameter list |
| `reference to add is ambiguous` | `add(int, double)` and `add(double, int)` called as `add(1, 2)` | Cast an argument |
| `unexpected type` | `ArrayList<int>` | `ArrayList<Integer>` |
| `cannot find symbol` | `ArrayList` without the import | `import java.util.ArrayList;` |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `IndexOutOfBoundsException` | `list.get(list.size())` | Use `i < list.size()` |
| `ArrayIndexOutOfBoundsException` | `grid[grid.length][0]` | Check rows and columns |
| `ConcurrentModificationException` | `list.remove(x)` inside `for (var x : list)` | Use `removeIf` |

---

## Tutorial 5: Classes, Objects, this, static and Access Modifiers

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `constructor cannot be applied to given types` | `new Rectangle()` after writing only `Rectangle(double, double)` | Add the no-argument constructor |
| `has private access` | `rec.length` from another class | Use a getter or setter |
| `has protected access` | Protected field used from an unrelated class in another package | Use a public method |
| `is not public in ... cannot be accessed from outside package` | Default-access member used from another package | Make it `public` or add a getter |
| `non-static variable this cannot be referenced from a static context` | `this` inside `main` | Use an object reference |
| `cannot find symbol` | Using a class from another package without `import` | Import it |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `NullPointerException` | `equals(other)` method reading `other.length` when `other` is `null` | Check for `null` |

> `==` compares references, not contents, and is not an error. Java passes the reference by value: a method can change the object, but cannot make the caller's variable point elsewhere.

---

## Tutorial 6: The Four Pillars of OOP

### Compilation errors

| Compile error (`javac`) | Code that causes it | Fix |
|---|---|---|
| `Shape is abstract; cannot be instantiated` | `new Shape()` | Create a subclass |
| `is not abstract and does not override abstract method` | `class Square extends Shape {}` | Implement every abstract method |
| `attempting to assign weaker access privileges` | `double pay()` implementing an interface without `public` | Add `public` |
| `missing method body, or declare abstract` | `double area();` in a normal class | Add a body or make both abstract |
| `has private access` | `acc.balance = -5000;` | Use `deposit()` |
| `cannot find symbol` | Calling `bark()` on an `Animal` variable holding a `Dog` | Cast after `instanceof` |

### Runtime exceptions

| Runtime exception / error | Code that causes it | Fix |
|---|---|---|
| `ClassCastException` | `Animal a = new Cat(); Dog d = (Dog) a;` | Check with `instanceof` |
