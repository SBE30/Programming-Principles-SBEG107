# Java Questions: References and Pass by Value

**Instructions:** Read each program carefully and determine the exact output. Write your answer before checking the answer key at the end.

---

## Question 1: Two References to the Same Array

```java
public class Question1 {
    public static void main(String[] args) {
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = arr1;

        arr1[2] = 99;

        System.out.println(arr1[2]);
        System.out.println(arr2[2]);
    }
}
```

**What is the output?**

```
arr1[2] = ?
arr2[2] = ?
```

---

## Question 2: Re-assigning a Reference

```java
public class Question2 {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;

        arr1 = new int[]{7, 8, 9};

        System.out.println(arr1[0]);
        System.out.println(arr2[0]);
        System.out.println(arr1[1]);
        System.out.println(arr2[1]);
    }
}
```

**What is the output?**

```
arr1[0] = ?
arr2[0] = ?
arr1[1] = ?
arr2[1] = ?
```

---

## Question 3: Pass by Value

```java
public class Question3 {

    public static void change(int x) {
        x = x + 10;
        System.out.println("Inside method: " + x);
    }

    public static void main(String[] args) {
        int A = 5;

        change(A);

        System.out.println("After method: " + A);
    }
}
```

**What is the output?**

```
Inside method: ?
After method: ?
```

---

---

# Answer Key

## Answer 1

```
99
99
```

**Explanation:** `arr2 = arr1` does not copy the array. Both variables hold the **same reference** to one array object in memory. Changing `arr1[2]` changes that shared array, so `arr2[2]` shows the change too.

```
arr1 ──┐
       ├──> [10, 20, 99, 40, 50]
arr2 ──┘
```

## Answer 2

```
7
1
8
2
```

**Explanation:** After `arr2 = arr1`, both point to `{1, 2, 3}`. Then `arr1 = new int[]{7, 8, 9}` makes `arr1` point to a **new array**. `arr2` still points to the old array, so it is not affected.

```
arr1 ──> [7, 8, 9]
arr2 ──> [1, 2, 3]
```

## Answer 3

```
Inside method: 15
After method: 5
```

**Explanation:** Java is always **pass by value**. For primitive types, the method receives a **copy** of `A`. Changing `x` inside the method only changes the copy, so `A` in `main` stays `5`.
