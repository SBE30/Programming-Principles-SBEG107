# Sheet 2: Conditional Statement — Solutions

**Course:** Basic Programming (SBE G107) | **Department:** SBME | **Cairo University**

---

## Index

- [Q1 — Positive or negative](#q1--positive-or-negative)
- [Q2 — Odd or even](#q2--odd-or-even)
- [Q3 — Number of days in a month](#q3--number-of-days-in-a-month)
- [Q4 — Vowel or consonant](#q4--vowel-or-consonant)
- [Q5 — Three numbers: equal / different](#q5--three-numbers-equal--different)
- [Q6 — Increasing or decreasing order](#q6--increasing-or-decreasing-order)
- [Q7 — Sort three numbers (ascending)](#q7--sort-three-numbers-ascending)
- [Q8 — Closest number to 100](#q8--closest-number-to-100)
- [Q9 — Triangle type](#q9--triangle-type)
- [Q10 — Electricity bill](#q10--electricity-bill)

> Each answer is a static method (`Q1()` … `Q10()`) inside the same class, each with its own `Scanner`:
> ```java
> import java.util.Scanner;
>
> public class Sheet2 {
>     public static void main(String[] args) {
>         Q1(); // call whichever question you want to run
>     }
>
>     // Q1() ... Q10() go here
> }
> ```

---

## Q1 — Positive or negative

**Question:** Write a Java program to get a number from the user and print whether it is positive or negative.

**Answer:**
```java
static void Q1() {
    Scanner input = new Scanner(System.in);

    System.out.println("enter a Number");
    int num = input.nextInt();
    if (num > 0) {
        System.out.println("The Number is +ve");
    } else if (num < 0) {
        System.out.println("The Number is -ve");
    } else {
        System.out.println("The Number is 0");
    }
}
```

**Output (input 5):**
```
enter a Number
5
The Number is +ve
```


---

## Q2 — Odd or even

**Question:** Write a Java program to get a number from the user and print whether it is odd or even.

**Answer:**
```java
static void Q2() {
    Scanner input = new Scanner(System.in);

    System.out.println("enter a Number");
    int num = input.nextInt();
    if (num % 2 == 0) {
        System.out.println("The Number is even");
    } else {
        System.out.println("The Number is odd");
    }
}
```

**Output (input 8):**
```
enter a Number
8
The Number is even
```

**Output (input 7):**
```
enter a Number
7
The Number is odd
```

---

## Q3 — Number of days in a month

**Question:** Write a Java program to find the number of days in a month.

**Expected output:**
```
Input a month number: 3

February has 31 days
```

> The sheet's example has a typo: month 3 is **March**, not February. The program prints `March has 31 days`.

**Answer:**
```java
static void Q3() {
    Scanner input = new Scanner(System.in);

    System.out.println("enter a Month Number");
    int monthNumbre = input.nextInt();

    switch (monthNumbre) {
        case 1:
            System.out.println("January has 31 days");
            break;
        case 2:
            System.out.println("February (28 days, or 29 days in a leap year)");
            break;
        case 3:
            System.out.println("March has 31 days");
            break;
        case 4:
            System.out.println("April has 30 days");
            break;
        case 5:
            System.out.println("May has 31 days");
            break;
        case 6:
            System.out.println("June has 30 days");
            break;
        case 7:
            System.out.println("July has 31 days");
            break;
        case 8:
            System.out.println("August has 31 days");
            break;
        case 9:
            System.out.println("September has 30 days");
            break;
        case 10:
            System.out.println("October has 31 days");
            break;
        case 11:
            System.out.println("November has 30 days");
            break;
        case 12:
            System.out.println("December has 31 days");
            break;
        default:
            System.out.println("Invalid Month number enter a number from 1 to 12");
    }
}
```


**Output (input 3):**
```
enter a Month Number
3
March has 31 days
```

**Output (input 13):**
```
enter a Month Number
13
Invalid Month number enter a number from 1 to 12
```

---

## Q4 — Vowel or consonant

**Question:** Write a Java program that takes the user to provide a single character from the alphabet. Print Vowel or Consonant, depending on the user input. If the user input is not a letter (between a and z or A and Z), or is a string of length > 1, print an error message.

**Expected output:**
```
Input an alphabet: p

Input letter is Consonant
```

**Your answer:**
```java
static void Q4() {
        enum Alphabet {
            A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z,
            a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z
        }

        Scanner input = new Scanner(System.in);

        System.out.print("Input an alphabet: ");
        String s = input.nextLine();

        try {
            Alphabet letter = Alphabet.valueOf(s);   // throws if s is not one of the constants

            switch (letter) {
                case A:
                case E:
                case I:
                case O:
                case U:
                case a:
                case e:
                case i:
                case o:
                case u:
                    System.out.println("Input letter is Vowel");
                    break;
                default:
                    System.out.println("Input letter is Consonant");
            }
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: enter a single letter (a-z or A-Z)");
        }
    }
```

**Output (input `p`):**
```
Input an alphabet: p
Input letter is Consonant
```

**Output (input `E`):**
```
Input an alphabet: E
Input letter is Vowel
```

**Output (input `5` or `ab`):**
```
Input an alphabet: 5
Error: enter a single letter (a-z or A-Z)
```

---

## Q5 — Three numbers: equal / different

**Question:** Write a Java program that accepts three numbers and prints "All numbers are equal" if all three numbers are equal, "All numbers are different" if all three numbers are different and "Neither all are equal or different" otherwise.

**Expected output:**
```
Input first number: 2564
Input second number: 3526
Input third number: 2456

All numbers are different
```

**Answer:**
```java
static void Q5() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input first number:");
    int Num1 = input.nextInt();
    System.out.print("Input second number:");
    int Num2 = input.nextInt();
    System.out.print("Input third number:");
    int Num3 = input.nextInt();

    if (Num1 == Num2 && Num2 == Num3) {
        System.out.println("All numbers are equal");
    } else if (Num1 != Num2 && Num2 != Num3 && Num3 != Num1) {
        System.out.println("All numbers are different");
    } else {
        System.out.println("Neither all are equal or different");
    }
}
```

**Output (2564, 3526, 2456):**
```
Input first number:2564
Input second number:3526
Input third number:2456
All numbers are different
```

---

## Q6 — Increasing or decreasing order

**Question:** Write a program that accepts three numbers from the user and prints "increasing" if the numbers are in increasing order, "decreasing" if the numbers are in decreasing order, and "Neither increasing or decreasing order" otherwise.

**Expected output:**
```
Input first number: 1524
Input second number: 2345
Input third number: 3321

Increasing order
```

**Answer:**
```java
static void Q6() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input first number:");
    int Num1 = input.nextInt();
    System.out.print("Input second number:");
    int Num2 = input.nextInt();
    System.out.print("Input third number:");
    int Num3 = input.nextInt();

    if (Num1 > Num2 && Num2 > Num3) {
        System.out.println("decreasing order");
    } else if (Num1 < Num2 && Num2 < Num3) {
        System.out.println("Increasing order");
    } else {
        System.out.println("Neither increasing or decreasing order");
    }
}
```

**Output (1524, 2345, 3321):**
```
Input first number:1524
Input second number:2345
Input third number:3321
Increasing order
```

---

## Q7 — Sort three numbers (ascending)

**Question:** Write a program that arranges (in ascending order) three numbers given by the user.

**Answer:**
```java
static void Q7() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input first number:");
    int Num1 = input.nextInt();
    System.out.print("Input second number:");
    int Num2 = input.nextInt();
    System.out.print("Input third number:");
    int Num3 = input.nextInt();

    if (Num1 > Num2) {
        int temp = Num1;
        Num1 = Num2;
        Num2 = temp;
    }
    if (Num2 > Num3) {
        int temp = Num3;
        Num3 = Num2;
        Num2 = temp;
        if (Num1 > Num2) {
            int temp2 = Num1;
            Num1 = Num2;
            Num2 = temp2;
        }
    }

    System.out.println(Num1);
    System.out.println(Num2);
    System.out.println(Num3);
}
```

**Output (9, 2, 5):**
```
Input first number:9
Input second number:2
Input third number:5
2
5
9
```


---

## Q8 — Closest number to 100

**Question:** Write a program that finds the closest number to 100 from three numbers given by the user.

**Expected output:**
```
Input first number: 1000
Input second number: 700
Input third number: -5

The closest number to 100 is -5
```

**Answer:**
```java
static void Q8() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input first number:");
    int Num1 = input.nextInt();
    System.out.print("Input second number:");
    int Num2 = input.nextInt();
    System.out.print("Input third number:");
    int Num3 = input.nextInt();

    int min1 = (Math.abs(100 - Num1) <= Math.abs(100 - Num2)) ? Num1 : Num2;
    int Min = (Math.abs(100 - min1) <= Math.abs(100 - Num3)) ? min1 : Num3;

    System.out.println("The closest number to 100 is " + Min);
}
```

**Output (1000, 700, -5):**
```
Input first number:1000
Input second number:700
Input third number:-5
The closest number to 100 is -5
```

**Explanation:** The distance from 100 is `|100 - n|`: 900, 600 and 105. The smallest is 105, so the answer is `-5`. The first comparison keeps the closer of the first two numbers, and the second compares that winner with the third.

---

## Q9 — Triangle type

**Question:** Write a program to check whether a triangle is equilateral, scalene or isosceles.

**Answer:**
```java
static void Q9() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input first Side:");
    int Side1 = input.nextInt();
    System.out.print("Input second Side:");
    int Side2 = input.nextInt();
    System.out.print("Input third Side:");
    int Side3 = input.nextInt();

    if (Side1 == Side2 && Side2 == Side3) {
        System.out.println("triangle is equilateral");
    } else if (Side1 == Side2 || Side2 == Side3 || Side1 == Side3) {
        System.out.println("triangle is isosceles");
    } else {
        System.out.println("triangle is scalene");
    }
}
```

**Output (5, 5, 5):**
```
Input first Side:5
Input second Side:5
Input third Side:5
triangle is equilateral
```

**Output (5, 5, 8):**
```
Input first Side:5
Input second Side:5
Input third Side:8
triangle is isosceles
```

**Output (3, 4, 5):**
```
Input first Side:3
Input second Side:4
Input third Side:5
triangle is scalene
```


---

## Q10 — Electricity bill

**Question:** Write a program to input electricity unit charge and calculate the total electricity bill according to the given condition:

| Units | Rate |
|---|---|
| First 50 units | LE 0.50 / unit |
| Next 100 units | LE 0.75 / unit |
| Next 100 units | LE 1.20 / unit |
| Above 250 units | LE 1.50 / unit |

An additional surcharge of 20% is added to the bill.

**Expected output:**
```
Input used units: 150
Output: 120 LE.
```

**Answer:**
```java
static void Q10() {
    Scanner input = new Scanner(System.in);

    System.out.print("Input used units:");
    int Units = input.nextInt();

    double Cost;

    if (Units < 50 && Units > 0) {
        Cost = Units * .5;
    } else if (Units <= 150) {
        Cost = 50 * .5 + (Units - 50) * .75;
    } else if (Units <= 250) {
        Cost = 50 * .5 + 100 * .75 + (Units - 150) * 1.2;
    } else {
        Cost = 50 * .5 + 100 * .75 + 100 * 1.2 + (Units - 250) * 1.5;
    }

    Cost = Cost * 1.2;

    System.out.println("Output: " + Cost + " LE.");
}
```

**Output (input 150):**
```
Input used units:150
Output: 120.0 LE.
```

(The sheet writes `120`. Java prints a `double` as `120.0`.)

More checks:

| Units | Calculation (before surcharge) | Output |
|---|---|---|
| 30 | 30 × 0.5 = 15 | `18.0 LE.` |
| 150 | 25 + 100 × 0.75 = 100 | `120.0 LE.` |
| 200 | 25 + 75 + 50 × 1.2 = 160 | `192.0 LE.` |
| 300 | 25 + 75 + 120 + 50 × 1.5 = 295 | `354.0 LE.` |
