# OOP Study Notes (from Quiz 1 and Quiz II)

## Contents

1. [Memory: stack and heap](#1-memory-stack-and-heap)
2. [Constructors and `super`](#2-constructors-and-super)
3. [Access modifiers](#3-access-modifiers)
4. [Overriding, overloading, hiding](#4-overriding-overloading-hiding)
5. [Polymorphism: what compiles vs. what runs](#5-polymorphism-what-compiles-vs-what-runs)
6. [Casting](#6-casting)
7. [`static` and `final`](#7-static-and-final)
8. [Abstract classes and interfaces](#8-abstract-classes-and-interfaces)
9. [Loops, integer division, array bounds](#9-loops-integer-division-array-bounds)
10. [Checklist for tracing questions](#10-checklist-for-tracing-questions)

The examples use this family:

```text
Person (abstract)
├── Patient
└── Doctor   implements CareProvider
    └── Surgeon
```

---

## 1. Memory: stack and heap

```java
Person p = new Doctor("House", 48, "Diagnostics");
```

- The **object** (`new Doctor(...)`) lives in the **heap**.
- The **local variable** `p`, which holds the reference, lives on the **stack**.

---

## 2. Constructors and `super`

- A class can have **more than one constructor**.
- If a constructor does not call `this(...)` or `super(...)`, Java inserts `super()` for you.
- So an explicit `super(...)` is only **required** when the parent has no no-argument constructor.

```java
public class Nurse extends Person {
    public Nurse(String name) {
        // Compile error: Java inserts super(), but Person() does not exist
    }
}
```

### Order of construction: parent first

`new Surgeon("Grey", 35)` runs `Person` → `Doctor` → `Surgeon`:

```text
Person created: Person Grey
Doctor created
Surgeon created
```

### Trap: calling an overridable method inside a constructor

`Person`'s constructor calls `describe()`, and `Patient` overrides it:

```java
public Patient(String name, int age, String patientId) {
    super(name, age);            // describe() runs in here
    this.patientId = patientId;  // assigned only afterwards
}
```

```text
Person created: Patient #null
```

The child's method runs, but the child's fields are not assigned yet.

---

## 3. Access modifiers

| Modifier | Same class | Same package | Subclass in another package | Everyone else |
|---|---|---|---|---|
| `private` | yes | no | no | no |
| (none) | yes | yes | no | no |
| `protected` | yes | yes | yes, through inheritance | no |
| `public` | yes | yes | yes | yes |

- `p.logAccess()` from `Main` is a **compile error**: it is `private`.
- `p.age` from a `Main` in **another package** is a **compile error**: `age` is `protected`.
- A subclass cannot read the parent's `private String name` directly. Use `getName()`.
- An override **cannot reduce visibility**: a `public` method cannot become `protected`.
- Best declaration for a name that never changes: `private final String name;`

---

## 4. Overriding, overloading, hiding

| | Where | Signature | Chosen |
|---|---|---|---|
| **Overriding** | child class | same name and parameters | at **runtime**, by the object |
| **Overloading** | same class, including inherited methods | same name, different parameters | at **compile time**, by the argument types |
| **Hiding** | child class, `static` method | same name and parameters | at **compile time**, by the class or reference type |

`@Override` is optional. It asks the compiler to check that you really are overriding.

In `Doctor`:

```java
public void greet(String other) { ... }  // overrides Person.greet(String)
public void greet(Patient p)    { ... }  // overloads greet
public static String category() { ... }  // hides Person.category()
```

```java
Doctor d = new Doctor("House", 50, "Diag");
d.greet(pt);            // Dr. House examines Wilson
d.greet(pt.getName());  // Dr. House greets Wilson
d.greet();              // Hello  (inherited from Person)
d.greet(null);          // Compile error: ambiguous, String or Patient?
```

---

## 5. Polymorphism: what compiles vs. what runs

> **The reference type decides what you may call. The object type decides which version runs.**

```java
Person p = new Surgeon("Grey", 35);
p.displayInfo();
```

- `Surgeon` has no `displayInfo()`, so **Doctor's** runs.
- It calls `super.displayInfo()`, which is **Person's**.
- Inside Person's method, `getRole()` still resolves to **Surgeon's**.

```text
Person accessed
Surgeon: Grey, age 35
 Specialty: Surgery
```

`badge()` is `final` in `Person`, but it calls `getRole()`, so it prints `Surgeon-Grey`. `final` stops overriding `badge()`, not the methods it calls.

A reference of an **interface** type only sees the interface's methods (plus those of `Object`):

```java
CareProvider c = new Doctor("House", 50, "Diag");
c.report();          // OK: default method
c.provideCare(pt);   // OK
Person p = c;        // Compile error: CareProvider is not a Person
```

---

## 6. Casting

- **Upcasting** (child → parent) is automatic and always safe.
- **Downcasting** (parent → child) needs a cast, and fails at runtime if the object is the wrong type.

```java
Person[] staff = new Person[3];
staff[0] = new Doctor("House", 50, "Diag");
staff[1] = new Surgeon("Grey", 35);

Doctor d1  = (Doctor) staff[1];   // OK: a Surgeon is a Doctor
Surgeon s1 = (Surgeon) staff[0];  // ClassCastException: a Doctor is not a Surgeon
staff[2].getRole();               // NullPointerException (if execution got here)
```

A new object array is filled with `null`.

To call a child-only method through a parent array, cast first:

```java
((Doctor) p[0]).provideCare((Patient) p[1]);
```

`(Doctor) p[1]`, where `p[1]` is a `Patient`, **compiles** (it might be a Doctor, as far as the compiler knows) and throws **ClassCastException** at runtime.

---

## 7. `static` and `final`

- A `static` field belongs to the **class**: one copy shared by all objects.
- `count++` in `Person`'s constructor runs **once per object**. A `Surgeon` is one object, so it counts once, even though three constructors run.

```java
new Doctor(...); new Surgeon(...); new Patient(...);
System.out.println(Person.getCount());  // 3
```

| `final` on a... | Means |
|---|---|
| variable | cannot be reassigned |
| method | cannot be overridden |
| class | cannot be extended |

---

## 8. Abstract classes and interfaces

| | Abstract class | Interface |
|---|---|---|
| Instance fields | yes | no (only constants) |
| Constructors | yes | no |
| Method bodies | yes | `default`, `static`, `private` |
| How many per class | extend **one** | implement **many** |

- Choose an **abstract class** to share fields, constructors and helper code across closely related classes.
- Choose an **interface** to give a common ability to classes that may be unrelated.
- A class does **not** have to implement a `default` method.

---

## 9. Loops, integer division, array bounds

### Scope in `do-while`

```java
do {
    int grade = input.nextInt();
} while (grade != -1);   // Compile error: grade exists only inside the braces
```

Fix: declare `int grade;` **before** `do`.

### Integer division happens before the assignment

```java
double average = total / count;           // 175 / 2 = 87, stored as 87.0
double average = (double) total / count;  // 87.5
```

### Array bounds

`new int[5]` has indexes `0` to `4`. The **sentinel** `-1` must not be stored:

```java
grades[count] = grade;   // input 90 80 70 60 50 -1: the -1 goes to index 5
                         // ArrayIndexOutOfBoundsException
```

Safer:

```java
grade = input.nextInt();
while (grade != -1 && count < grades.length) {
    grades[count++] = grade;
    grade = input.nextInt();
}
for (int i = 0; i < count; i++) {   // <  not  <=
    total += grades[i];
}
```

Also check `count > 0` before dividing by it.

---

## 10. Checklist for tracing questions

1. **Does it compile?** Check access, variable scope, the reference type, and ambiguous overloads.
2. **Which overload?** Decide from the *declared* types of the arguments.
3. **Which override?** Decide from the *actual object*.
4. **Constructors?** Parent first; watch for overridden methods called too early.
5. **Runtime errors?** Look for `null` elements, bad casts and index limits.
6. **Arithmetic?** `int / int` drops the fraction.
