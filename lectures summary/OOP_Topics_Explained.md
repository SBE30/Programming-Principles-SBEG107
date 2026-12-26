# OOP Topics Explained with New Examples

Each topic from Quiz 1 and Quiz II, explained with an example that is **not** from the quizzes.
Every example with a `Main` class is complete: save it as `Main.java` and run it.

For a short revision sheet, see [OOP_Quiz_Notes.md](OOP_Quiz_Notes.md).

---

## 1. Memory: stack and heap

Java uses two areas of memory that matter here:

- The **stack** holds local variables. Each method call gets its own frame, which disappears when the method returns.
- The **heap** holds objects created with `new`.

A variable of a class type does not contain the object. It contains a **reference** that points to it. Copying the variable copies the reference, not the object.

```java
class Box {
    int value;
}

public class Main {
    public static void main(String[] args) {
        Box a = new Box();   // one object in the heap, a is on the stack
        Box b = a;           // second reference, same object
        b.value = 7;
        System.out.println(a.value);

        b = new Box();       // b now points to a different object
        b.value = 100;
        System.out.println(a.value);
    }
}
```

```text
7
7
```

---

## 2. Constructors and `super`

A **constructor** sets up a new object. It has the class's name and no return type.

- A class may have several constructors, as long as their parameters differ.
- `this(...)` calls another constructor of the same class.
- `super(...)` calls the parent's constructor.
- Either one must be the **first** statement (the rule in Java versions before 25, which is what your course code follows).
- If you write neither, Java adds `super()`. If the parent has no no-argument constructor, you get a compile error.

The parent is always built before the child, because the child may depend on what the parent set up.

```java
class Vehicle {
    Vehicle(String plate) {
        System.out.println("Vehicle " + plate);
    }
}

class Car extends Vehicle {
    Car(String plate) {
        super(plate);            // required: Vehicle has no Vehicle()
        System.out.println("Car ready");
    }

    Car() {
        this("NO-PLATE");        // reuse the constructor above
        System.out.println("Default car");
    }
}

public class Main {
    public static void main(String[] args) {
        new Car();
    }
}
```

```text
Vehicle NO-PLATE
Car ready
Default car
```

### The danger: overridden methods inside a constructor

If the parent's constructor calls a method that the child overrides, the **child's** version runs before the child's fields have been assigned.

```java
class Account {
    Account() {
        System.out.println(label());
    }
    String label() { return "Account"; }
}

class Savings extends Account {
    private int rate;

    Savings(int rate) {
        super();                 // label() runs here, rate is still 0
        this.rate = rate;
        System.out.println(label());
    }

    @Override
    String label() { return "Savings at " + rate + "%"; }
}

public class Main {
    public static void main(String[] args) {
        new Savings(5);
    }
}
```

```text
Savings at 0%
Savings at 5%
```

A field not yet assigned holds its default: `0` for numbers, `false` for booleans, `null` for objects.

---

## 3. Access modifiers

Access modifiers control **who may use** a field or method. This is how encapsulation works: keep data `private` and expose methods that protect it.

| Modifier | Who can use it |
|---|---|
| `private` | only the same class |
| (none) | the same package |
| `protected` | the same package, and subclasses |
| `public` | everyone |

```java
class Thermostat {
    private int degrees = 20;          // nobody outside can set it directly

    public int getDegrees() { return degrees; }

    public void setDegrees(int d) {
        if (d >= 10 && d <= 30) {      // the class guards its own data
            degrees = d;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thermostat t = new Thermostat();
        t.setDegrees(95);              // ignored
        System.out.println(t.getDegrees());
        t.setDegrees(25);
        System.out.println(t.getDegrees());
        // t.degrees = 95;             // compile error: degrees is private
    }
}
```

```text
20
25
```

A private member is still part of the child object. The child just cannot name it, so it goes through the parent's public or protected methods.

---

## 4. Overriding, overloading and hiding

- **Overriding:** a child replaces an instance method that has the same name and parameters. Chosen at **runtime** by the object.
- **Overloading:** several methods share a name but take different parameters. Chosen at **compile time** by the argument's declared type.
- **Hiding:** a child declares a `static` method with the same signature as the parent's. Chosen at **compile time** by the type written before the dot.

```java
class Printer {
    static String brand() { return "Generic"; }
    void print(Object o) { System.out.println("Printing an object"); }
    void print(String s) { System.out.println("Printing text"); }   // overload
}

class ColorPrinter extends Printer {
    static String brand() { return "Rainbow"; }                    // hiding
    @Override
    void print(String s) { System.out.println("Printing in color"); }  // override
}

public class Main {
    public static void main(String[] args) {
        Printer p = new ColorPrinter();
        Object message = "hi";

        p.print("hi");       // overload String, then ColorPrinter's override
        p.print(message);    // declared type is Object, so print(Object)

        System.out.println(Printer.brand());
        System.out.println(ColorPrinter.brand());
    }
}
```

```text
Printing in color
Printing an object
Generic
Rainbow
```

`p.print(message)` is the surprising line: the value is a `String`, but the compiler only sees `Object`.

---

## 5. Polymorphism

**Polymorphism** means one reference type can stand for many object types, and each object behaves in its own way.

Two questions, in this order:

1. **Is the call allowed?** The compiler looks at the **reference** type.
2. **Which code runs?** Java looks at the **object** type.

```java
abstract class Animal {
    abstract String sound();

    void speak() {                        // written once, works for all animals
        System.out.println("I say " + sound());
    }
}

class Dog extends Animal {
    String sound() { return "Woof"; }
    void fetch() { System.out.println("Fetching"); }
}

class Cat extends Animal {
    String sound() { return "Meow"; }
}

public class Main {
    public static void main(String[] args) {
        Animal[] pets = { new Dog(), new Cat() };
        for (Animal a : pets) {
            a.speak();
        }
        // pets[0].fetch();               // compile error: Animal has no fetch()
    }
}
```

```text
I say Woof
I say Meow
```

### `super.method()`

A child can add to the parent's behaviour instead of replacing all of it.

```java
class Email {
    void send() { System.out.println("Sending"); }
}

class SignedEmail extends Email {
    @Override
    void send() {
        System.out.println("Signing");
        super.send();                     // then do what Email does
    }
}

public class Main {
    public static void main(String[] args) {
        Email e = new SignedEmail();
        e.send();
    }
}
```

```text
Signing
Sending
```

---

## 6. Casting

- **Upcasting** treats a child as its parent. It is automatic and safe.
- **Downcasting** treats a parent reference as a child. You must write the cast, and Java checks it at runtime.

A cast never changes the object. It only changes how you are allowed to look at it. Use `instanceof` to check first.

```java
class Shape { }
class Circle extends Shape {
    void roll() { System.out.println("Rolling"); }
}
class Square extends Shape { }

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(), new Square() };

        for (Shape s : shapes) {
            if (s instanceof Circle) {
                ((Circle) s).roll();
            } else {
                System.out.println("Cannot roll");
            }
        }

        try {
            Circle c = (Circle) shapes[1];     // compiles, fails when run
        } catch (ClassCastException e) {
            System.out.println("Not a circle");
        }
    }
}
```

```text
Rolling
Cannot roll
Not a circle
```

### `null` in arrays

A new array of objects holds `null` in every slot. Calling a method on `null` throws `NullPointerException`.

```java
public class Main {
    public static void main(String[] args) {
        String[] names = new String[2];
        names[0] = "Mona";
        System.out.println(names[0].length());
        System.out.println(names[1]);
        try {
            names[1].length();
        } catch (NullPointerException e) {
            System.out.println("Empty slot");
        }
    }
}
```

```text
4
null
Empty slot
```

---

## 7. `static` and `final`

**`static`** means "belongs to the class, not to one object". There is one copy, shared by all.

**`final`** means "cannot be changed": a variable cannot be reassigned, a method cannot be overridden, a class cannot be extended.

```java
class Ticket {
    private static int issued = 0;       // one counter for the whole class
    private final int number;            // each ticket's own, set once

    Ticket() {
        issued++;
        number = issued;
    }

    int getNumber() { return number; }
    static int getIssued() { return issued; }
}

public class Main {
    public static void main(String[] args) {
        Ticket first = new Ticket();
        Ticket second = new Ticket();
        System.out.println(first.getNumber());
        System.out.println(second.getNumber());
        System.out.println(Ticket.getIssued());

        final int[] scores = { 1, 2 };
        scores[0] = 9;                   // allowed: the contents can change
        // scores = new int[5];          // compile error: the reference cannot
        System.out.println(scores[0]);
    }
}
```

```text
1
2
2
9
```

---

## 8. Abstract classes and interfaces

An **abstract class** is an unfinished class. You cannot create it with `new`. It can hold fields, constructors and finished methods, and it can leave some methods for the children.

An **interface** is a promise about what a class can do. Unrelated classes can make the same promise. A `default` method gives a ready-made body that a class may keep or override.

```java
interface Chargeable {
    void charge();

    default void status() { System.out.println("Battery OK"); }
}

abstract class Device {
    private final String name;                 // shared state

    Device(String name) { this.name = name; }

    String getName() { return name; }

    abstract void start();                     // each child must write this
}

class Phone extends Device implements Chargeable {
    Phone() { super("Phone"); }
    void start() { System.out.println(getName() + " booting"); }
    public void charge() { System.out.println(getName() + " charging"); }
}

class Scooter implements Chargeable {          // not a Device at all
    public void charge() { System.out.println("Scooter charging"); }
    @Override
    public void status() { System.out.println("Battery low"); }
}

public class Main {
    public static void main(String[] args) {
        new Phone().start();

        Chargeable[] items = { new Phone(), new Scooter() };
        for (Chargeable c : items) {
            c.charge();
            c.status();
        }
    }
}
```

```text
Phone booting
Phone charging
Battery OK
Scooter charging
Battery low
```

Interface methods are `public`, so the class that implements them must say `public` too.

---

## 9. Loops, integer division and array bounds

### `while` vs. `do-while`

`while` checks first and may run zero times. `do-while` runs first and checks after, so it runs at least once. A variable declared inside the braces does not exist in the condition.

```java
public class Main {
    public static void main(String[] args) {
        int n = 10;
        while (n < 5) {
            System.out.println("while body");
        }
        do {
            System.out.println("do body");
        } while (n < 5);
    }
}
```

```text
do body
```

### Integer division

When both sides are `int`, the result is an `int` and the fraction is dropped.

```java
public class Main {
    public static void main(String[] args) {
        int goals = 7;
        int matches = 2;
        System.out.println(goals / matches);
        double wrong = goals / matches;
        System.out.println(wrong);
        System.out.println((double) goals / matches);
    }
}
```

```text
3
3.0
3.5
```

### Sentinel values and array bounds

A **sentinel** is a special input that means "stop". It is a signal, not data, so test it **before** storing it. Also stop when the array is full.

```java
public class Main {
    public static void main(String[] args) {
        int[] input = { 4, 8, 6, -1 };       // stands in for typed values
        int[] stored = new int[5];
        int count = 0;
        int i = 0;

        while (input[i] != -1 && count < stored.length) {
            stored[count] = input[i];
            count++;
            i++;
        }

        int total = 0;
        for (int k = 0; k < count; k++) {    // k < count, never k <= count
            total += stored[k];
        }
        if (count > 0) {
            System.out.println((double) total / count);
        }
    }
}
```

```text
6.0
```

---

## Practice

Predict the output before reading the answer.

```java
class Parent {
    static String kind() { return "P"; }
    String who() { return "parent"; }
    void show() { System.out.println(kind() + " " + who()); }
}

class Child extends Parent {
    static String kind() { return "C"; }
    @Override
    String who() { return "child"; }
}

public class Main {
    public static void main(String[] args) {
        Parent x = new Child();
        x.show();
    }
}
```

<details>
<summary>Answer</summary>

```text
P child
```

`who()` is overridden, so the object decides. `kind()` is static and called from inside `Parent`, so it is `Parent.kind()`.
</details>
