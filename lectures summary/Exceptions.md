# Java Compilation Errors and Runtime Exceptions

A reference based on Java 21. It covers the common `javac` errors, the unchecked exceptions in `java.lang`, and the exceptions and errors you are most likely to meet from the rest of the JDK. Libraries and your own code can define more.

## Contents

1. [The basics](#1-the-basics)
2. [Compilation errors](#2-compilation-errors)
3. [Runtime exceptions (unchecked)](#3-runtime-exceptions-unchecked)
4. [Checked exceptions](#4-checked-exceptions)
5. [JVM errors](#5-jvm-errors)
6. [Handling exceptions](#6-handling-exceptions)
7. [Reading a stack trace](#7-reading-a-stack-trace)

---

## 1. The basics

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

## 2. Compilation errors

Exact wording can differ between compiler versions and IDEs (Eclipse words them differently from `javac`).

### 2.1 Syntax errors

| Message | Cause | Fix |
|---|---|---|
| `';' expected` | Missing semicolon | Add it, often at the end of the previous line |
| `')' expected` / `']' expected` | Unbalanced brackets | Match every opening bracket |
| `<identifier> expected` | A statement placed directly in a class body, or a missing name | Move the statement into a method or block |
| `illegal start of expression` | e.g. `public` on a local variable, or a method inside a method | Check braces and modifiers |
| `reached end of file while parsing` | Missing `}` | Close all blocks |
| `class, interface, enum, or record expected` | Extra `}` or code outside a class | Remove the brace or move the code inside |
| `not a statement` | e.g. `x == 5;` | Write a real statement (`x = 5;`) |
| `unclosed string literal` | Missing closing quote | Close the quote; use a text block for multiple lines |
| `unclosed comment` | `/*` without `*/` | Close the comment |
| `illegal character` | Curly quotes or other copied symbols | Retype the character |
| `'else' without 'if'` | Semicolon after `if (...)`, or missing braces | Remove the semicolon or add braces |

### 2.2 Names and symbols

```java
int count = 0;
cont++;                         // cannot find symbol
```

| Message | Cause | Fix |
|---|---|---|
| `cannot find symbol` | Typo, missing import, wrong scope, undeclared name | Check spelling, case, imports and scope |
| `package ... does not exist` | Wrong import or missing dependency | Fix the import or add the JAR to the classpath |
| `variable x is already defined` | Same name declared twice in one scope | Rename or reuse the variable |
| `reference to X is ambiguous` | Two imports provide the same name, or two overloads match | Use the full name, or cast the argument |
| `class X is public, should be declared in a file named X.java` | File name does not match | Rename the file or the class |
| `duplicate class` | Two classes with the same full name | Remove or rename one |

### 2.3 Types

```java
int n = "hello";                // incompatible types
long big = 3000000000;          // integer number too large (use 3000000000L)
float f = 1.5;                  // possible lossy conversion (use 1.5f)
```

| Message | Cause | Fix |
|---|---|---|
| `incompatible types` | Value does not fit the target type | Convert or change the type |
| `incompatible types: possible lossy conversion` | Narrowing without a cast | Cast, e.g. `(int) value` |
| `bad operand types for binary operator` | e.g. `boolean + int`, `String > String` | Use compatible operands or `compareTo` |
| `inconvertible types` / `cannot be converted to` | Cast between unrelated types | Fix the design; the cast can never work |
| `int cannot be dereferenced` | Calling a method on a primitive | Use a wrapper, e.g. `Integer.toString(x)` |
| `integer number too large` | Literal exceeds `int` range | Add the `L` suffix |
| `unexpected type` | e.g. `List<int>`, or assigning to a value | Use `List<Integer>`; assign only to variables |
| `generic array creation` | `new T[10]` or `new List<String>[10]` | Use a `List`, or an unchecked cast with care |
| `cannot infer type for local variable` | `var x;` or `var x = null;` | Give a value with a clear type |

### 2.4 Variables and control flow

```java
int total;
System.out.println(total);      // variable total might not have been initialized
```

| Message | Cause | Fix |
|---|---|---|
| `variable might not have been initialized` | A local is read before every path assigns it | Initialise it on all paths |
| `cannot assign a value to final variable` | Reassigning a `final` | Remove `final` or use a new variable |
| `local variables referenced from a lambda expression must be final or effectively final` | A captured local is modified | Copy to a final variable, or use a holder |
| `missing return statement` | Some path returns nothing | Return or throw on every path |
| `unreachable statement` | Code after `return`, `break`, `throw` or an endless loop | Remove or move it |
| `break outside switch or loop` / `continue outside of loop` | Misplaced keyword | Move it inside a loop |
| `duplicate case label` | Repeated value in a `switch` | Remove the duplicate |
| `constant expression required` | Non-constant `case` label | Use a `static final` constant or enum |
| `the switch expression does not cover all possible input values` | Non-exhaustive switch expression | Add `default` or the missing cases |
| `this case label is dominated by a preceding case label` | A broad pattern hides a later one | Put specific patterns first |

### 2.5 Methods, classes and inheritance

| Message | Cause | Fix |
|---|---|---|
| `method X cannot be applied to given types` | Wrong number or type of arguments | Match the signature |
| `no suitable method found` / `no suitable constructor found` | No overload matches | Check argument types |
| `non-static method cannot be referenced from a static context` | Calling an instance method from `static` code | Create an object, or make the method static |
| `non-static variable cannot be referenced from a static context` | Same, for fields | Same fix |
| `X is abstract; cannot be instantiated` | `new` on an abstract class or interface | Instantiate a concrete subclass |
| `X is not abstract and does not override abstract method` | Missing implementation | Implement it, or declare the class abstract |
| `X has private access in Y` | Accessing a private member | Use a public method, or change access |
| `attempting to assign weaker access privileges` | Override is less visible than the parent method | Keep the same or wider access |
| `return type is incompatible` | Override changes the return type | Use the same type or a subtype |
| `overridden method is final` | Overriding a `final` method | Do not override it |
| `cannot inherit from final X` | Extending a `final` class | Use composition |
| `method does not override or implement a method from a supertype` | Wrong `@Override` signature | Match the parent signature |
| `call to super must be first statement in constructor` | Code before `super()`/`this()` (Java 21 and earlier) | Move the call first |
| `constructor X in class X cannot be applied to given types` | Parent has no no-argument constructor | Call `super(...)` explicitly |
| `missing method body, or declare abstract` | No braces on a normal method | Add a body or `abstract` |
| `cyclic inheritance involving X` | `A extends B extends A` | Break the cycle |
| `class X is not within bounds of type-variable` / `is not within its bound` | Type argument violates a generic bound | Use a type that satisfies it |
| `name clash: ... have the same erasure` | Overloads differ only by generic type | Rename one method |

### 2.6 Exception-related compile errors

| Message | Cause | Fix |
|---|---|---|
| `unreported exception X; must be caught or declared to be thrown` | Checked exception not handled | Use `try`/`catch` or add `throws` |
| `exception X is never thrown in body of corresponding try statement` | Catching a checked exception that cannot occur | Remove the `catch` |
| `exception X has already been caught` | A broad `catch` comes before a narrow one | Order from specific to general |
| `overridden method does not throw X` | Override adds a new checked exception | Catch it inside, or widen the parent's `throws` |
| `Alternatives in a multi-catch statement cannot be related by subclassing` | e.g. `IOException \| FileNotFoundException` | Keep only the parent type |

### 2.7 Warnings (not errors)

`unchecked or unsafe operations`, `uses or overrides a deprecated API` and `[removal]` still produce class files. Compile with `-Xlint:all` to see details.

---

## 3. Runtime exceptions (unchecked)

### 3.1 `java.lang`

| Exception | Thrown when | Typical trigger | Prevention |
|---|---|---|---|
| `ArithmeticException` | Illegal arithmetic | `10 / 0` with integers (`10.0 / 0` gives `Infinity`) | Check the divisor |
| `ArrayIndexOutOfBoundsException` | Bad array index | `a[a.length]` | Check against `length` |
| `ArrayStoreException` | Wrong type stored in an array | `Object[] o = new String[1]; o[0] = 1;` | Prefer generic collections |
| `ClassCastException` | Invalid cast | `(Integer) (Object) "a"` | Check with `instanceof` |
| `EnumConstantNotPresentException` | Annotation refers to a removed enum constant | Mismatched library versions | Rebuild against matching versions |
| `IllegalArgumentException` | Invalid argument | `new ArrayList<>(-1)` | Validate input |
| `IllegalCallerException` | Caller is not permitted | Restricted module API | Call from an allowed module |
| `IllegalMonitorStateException` | Lock not held | `obj.wait()` outside `synchronized(obj)` | Synchronize on the same object |
| `IllegalStateException` | Object is in the wrong state | Calling `iterator.remove()` before `next()` | Follow the call order |
| `IllegalThreadStateException` | Invalid thread operation | Calling `start()` twice | Create a new thread |
| `IndexOutOfBoundsException` | Index out of range | `List.of(1).get(1)` | Check against `size()` |
| `LayerInstantiationException` | A module layer cannot be created | Conflicting modules | Fix module configuration |
| `MatchException` | Exhaustive switch or record pattern fails at run time | Sealed type changed without recompiling | Recompile everything |
| `NegativeArraySizeException` | Negative array length | `new int[-1]` | Validate the size |
| `NullPointerException` | Using `null` as an object | `String s = null; s.length();` | Check for null, `Objects.requireNonNull`, `Optional` |
| `NumberFormatException` | Text is not a number | `Integer.parseInt("abc")` | Validate or catch |
| `SecurityException` | Operation not allowed | Defining a class in a `java.*` package | Respect the restriction |
| `StringIndexOutOfBoundsException` | Bad string index | `"abc".charAt(3)` | Check against `length()` |
| `TypeNotPresentException` | A type named in generics or annotations is missing | Missing JAR | Add the dependency |
| `UnsupportedOperationException` | Operation not supported | `List.of(1).add(2)` | Copy into a mutable collection |
| `WrongThreadException` | Method called from the wrong thread | Some virtual-thread and memory APIs | Call from the owning thread |

### 3.2 Other common unchecked exceptions

| Exception | Package | Thrown when |
|---|---|---|
| `ConcurrentModificationException` | `java.util` | A collection is changed while being iterated |
| `NoSuchElementException` | `java.util` | `next()` or `get()` on something empty |
| `InputMismatchException` | `java.util` | `Scanner` reads the wrong type |
| `EmptyStackException` | `java.util` | `pop()` or `peek()` on an empty `Stack` |
| `MissingResourceException` | `java.util` | Resource bundle or key not found |
| `IllegalFormatException` | `java.util` | Bad `String.format` pattern or argument |
| `DateTimeException` | `java.time` | Invalid date or time, e.g. 30 February |
| `DateTimeParseException` | `java.time.format` | Text cannot be parsed as a date or time |
| `UncheckedIOException` | `java.io` | An `IOException` wrapped, common in streams |
| `CompletionException` | `java.util.concurrent` | A `CompletableFuture` failed during `join()` |
| `CancellationException` | `java.util.concurrent` | Reading the result of a cancelled task |
| `RejectedExecutionException` | `java.util.concurrent` | Executor cannot accept a task |
| `PatternSyntaxException` | `java.util.regex` | Invalid regular expression |

```java
// Throws ConcurrentModificationException
for (String s : list) {
    if (s.isEmpty()) list.remove(s);
}

// Safe
list.removeIf(String::isEmpty);
```

---

## 4. Checked exceptions

The compiler forces you to catch or declare these.

| Exception | Thrown when |
|---|---|
| `IOException` | Input or output fails |
| `FileNotFoundException` | A file cannot be opened |
| `NoSuchFileException` | NIO cannot find the file |
| `EOFException` | Input ends unexpectedly |
| `SocketException` / `SocketTimeoutException` | Network problem or timeout |
| `UnknownHostException` | Host name cannot be resolved |
| `MalformedURLException` / `URISyntaxException` | Badly formed address |
| `SQLException` | Database access fails |
| `ClassNotFoundException` | `Class.forName` cannot find a class |
| `NoSuchMethodException` / `NoSuchFieldException` | Reflection cannot find a member |
| `IllegalAccessException` | Reflection is denied access |
| `InstantiationException` | Reflection cannot create an instance |
| `InvocationTargetException` | A reflectively called method threw |
| `CloneNotSupportedException` | `clone()` without `Cloneable` |
| `InterruptedException` | A waiting or sleeping thread is interrupted |
| `ExecutionException` | A task failed, seen through `Future.get()` |
| `TimeoutException` | A wait exceeded its limit |
| `ParseException` | `java.text` parsing fails |
| `NotSerializableException` | Serializing an object that is not `Serializable` |

---

## 5. JVM errors

These are not exceptions, but they also appear at run time. Fix the cause instead of catching them.

| Error | Meaning | Common fix |
|---|---|---|
| `StackOverflowError` | Call stack is too deep | Fix the recursion's base case |
| `OutOfMemoryError` | Not enough memory | Fix leaks, or raise `-Xmx` |
| `NoClassDefFoundError` | Class present at compile time, unavailable at run time | Check the runtime classpath and earlier errors |
| `ExceptionInInitializerError` | A static initializer threw | Read the `Caused by` section |
| `UnsupportedClassVersionError` | Compiled with a newer Java than the one running | Upgrade the runtime or use `--release` |
| `NoSuchMethodError` / `NoSuchFieldError` | Binary mismatch between versions | Rebuild; resolve dependency conflicts |
| `AbstractMethodError` | Implementation is older than its interface | Rebuild against the same version |
| `IllegalAccessError` | Access rules changed after compilation | Rebuild; check modules |
| `UnsatisfiedLinkError` | Native library not found | Check `java.library.path` |
| `VerifyError` / `ClassFormatError` | Invalid bytecode or class file | Rebuild; check bytecode tools |
| `AssertionError` | An `assert` failed (enabled with `-ea`) | Fix the broken assumption |

---

## 6. Handling exceptions

```java
try (BufferedReader reader = Files.newBufferedReader(path)) {   // closed automatically
    return reader.readLine();
} catch (NoSuchFileException e) {                               // specific first
    return "";
} catch (IOException e) {
    throw new UncheckedIOException("Could not read " + path, e); // keep the cause
} finally {
    System.out.println("done");                                 // runs either way
}
```

Custom exceptions:

```java
public class InsufficientFundsException extends Exception {      // checked
    public InsufficientFundsException(String message) {
        super(message);
    }
}
```

Extend `RuntimeException` instead to make it unchecked.

Good practices:

- Catch the most specific type you can handle.
- Never leave a `catch` block empty.
- Keep the original exception as the cause when wrapping.
- Do not catch `Throwable` or `Error` in normal code.
- Do not use exceptions for ordinary control flow.
- After catching `InterruptedException`, rethrow it or call `Thread.currentThread().interrupt()`.

---

## 7. Reading a stack trace

```
Exception in thread "main" java.lang.IllegalStateException: Could not load user
    at app.UserService.load(UserService.java:42)
    at app.Main.main(Main.java:10)
Caused by: java.lang.NullPointerException: Cannot invoke "String.length()" because "name" is null
    at app.UserRepository.find(UserRepository.java:17)
    ... 2 more
```

1. The first line gives the exception type and message.
2. The `at` lines list the calls, most recent first.
3. The last `Caused by` is usually the real problem.
4. Start with the first line that points to your own code.
