# Java Practice Sheet: 30 Problem-Solving Questions

**Topics:** Syntax, Output, Comments, Variables, Data Types, Type Casting, Operators, Strings, Math, Booleans, If...Else, Switch

Each question is followed by its expected output and a full solution.

---

## Part 1: Java Syntax, Output and Comments

**1. Write a Java program to print 'Welcome to Java' on screen and your name on a separate line.**

Expected output:

```
Welcome to Java
Adam Ahmed
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Java");
        System.out.println("Adam Ahmed");
    }
}
```

---

**2. Write a Java program that prints the following star pattern using only `System.out.println`.**

Expected output:

```
*
**
***
****
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("*");
        System.out.println("**");
        System.out.println("***");
        System.out.println("****");
    }
}
```

---

**3. Write a Java program that reads a student's name and score, then prints them in one line using `printf`. The score must be shown with 2 decimal places.**

Expected output:

```
Input name: Ali
Input score: 95.5678

Name: Ali | Score: 95.57
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input name: ");
        String name = in.nextLine();
        System.out.print("Input score: ");
        double score = in.nextDouble();

        System.out.printf("Name: %s | Score: %.2f%n", name, score);
    }
}
```

---

**4. Write the following program, then write exactly what it prints. Explain which lines are ignored.**

```java
public class Main {
    public static void main(String[] args) {
        // System.out.println("A");
        System.out.println("B");
        /* System.out.println("C");
           System.out.println("D"); */
        System.out.println("E"); // System.out.println("F");
        System.out.println("G" /* H */ + "I");
    }
}
```

Expected output:

```
B
E
GI
```

**Solution:**

The program is the one given above. Explanation:

- `// System.out.println("A");` is a single-line comment, so `A` is not printed.
- The `/* ... */` block comments out both the `C` and `D` lines.
- On the `E` line, everything after `//` is a comment, so `F` is not printed.
- In `"G" /* H */ + "I"`, the inline comment is removed, leaving `"G" + "I"`, which prints `GI`.

---

## Part 2: Java Variables

**5. Write a Java program that reads two integers and swaps their values without using a third variable.**

Expected output:

```
Input first integer: 10
Input second integer: 20

After swap: first = 20, second = 10
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first integer: ");
        int a = in.nextInt();
        System.out.print("Input second integer: ");
        int b = in.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swap: first = " + a + ", second = " + b);
    }
}
```

---

**6. Write a Java program that reads the radius of a circle and calculates its area and circumference. Declare PI as a constant using `final` (PI = 3.14159).**

(Area = PI * r^2, Circumference = 2 * PI * r)

Expected output:

```
Input radius: 5

Area = 78.54
Circumference = 31.42
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final double PI = 3.14159;
        Scanner in = new Scanner(System.in);

        System.out.print("Input radius: ");
        double r = in.nextDouble();

        double area = PI * r * r;
        double circumference = 2 * PI * r;

        System.out.printf("Area = %.2f%n", area);
        System.out.printf("Circumference = %.2f%n", circumference);
    }
}
```

---

## Part 3: Java Data Types

**7. Write a Java program that prints the minimum and maximum values of the data types `byte`, `short`, `int` and `long`.**

Expected output:

```
byte: -128 to 127
short: -32768 to 32767
int: -2147483648 to 2147483647
long: -9223372036854775808 to 9223372036854775807
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("byte: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("short: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("int: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
    }
}
```

---

**8. Write a Java program that adds 1 to `Integer.MAX_VALUE` once using an `int` and once using a `long`. Print both results and explain the difference.**

Expected output:

```
int: -2147483648
long: 2147483648
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        int x = Integer.MAX_VALUE;
        System.out.println("int: " + (x + 1));

        long y = Integer.MAX_VALUE;
        System.out.println("long: " + (y + 1));
    }
}
```

Explanation: an `int` can hold at most 2147483647. Adding 1 overflows and wraps around to the minimum value (-2147483648). A `long` has a much larger range, so it stores 2147483648 correctly.

---

**9. Write a Java program that reads an employee's age, salary, grade (a single character) and whether he is a manager (true/false), then prints each value with a label. Use the most suitable data type for each.**

Expected output:

```
Input age: 28
Input salary: 5500.5
Input grade: A
Is manager (true/false): true

Age: 28
Salary: 5500.5
Grade: A
Manager: true
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input age: ");
        int age = in.nextInt();
        System.out.print("Input salary: ");
        double salary = in.nextDouble();
        System.out.print("Input grade: ");
        char grade = in.next().charAt(0);
        System.out.print("Is manager (true/false): ");
        boolean manager = in.nextBoolean();

        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Manager: " + manager);
    }
}
```

---

## Part 4: Java Type Casting

**10. Write a Java program that reads a price (double) and prints it as an `int` in two ways: truncated (by casting) and rounded to the nearest integer.**

Expected output:

```
Input price: 9.99

Truncated: 9
Rounded: 10
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input price: ");
        double price = in.nextDouble();

        int truncated = (int) price;
        int rounded = (int) Math.round(price);

        System.out.println("Truncated: " + truncated);
        System.out.println("Rounded: " + rounded);
    }
}
```

---

**11. Write a Java program that reads two integers and divides the first by the second. Print the result once using integer division and once as a decimal value using type casting.**

Expected output:

```
Input first integer: 7
Input second integer: 2

Integer division: 3
Decimal division: 3.5
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first integer: ");
        int a = in.nextInt();
        System.out.print("Input second integer: ");
        int b = in.nextInt();

        System.out.println("Integer division: " + (a / b));
        System.out.println("Decimal division: " + ((double) a / b));
    }
}
```

---

**12. Write a Java program that reads a single letter and prints its ASCII code and the next letter in the alphabet.**

Expected output:

```
Input a letter: A

ASCII code: 65
Next letter: B
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a letter: ");
        char c = in.next().charAt(0);

        int ascii = c;
        char next = (char) (c + 1);

        System.out.println("ASCII code: " + ascii);
        System.out.println("Next letter: " + next);
    }
}
```

---

## Part 5: Java Operators

**13. Write a Java program that reads a number of seconds and converts it into hours, minutes and seconds.**

For example, 3725 seconds = 1 hour + 2 minutes + 5 seconds

Expected output:

```
Input seconds: 3725

3725 seconds = 1h 2m 5s
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input seconds: ");
        int total = in.nextInt();

        int hours = total / 3600;
        int minutes = (total % 3600) / 60;
        int seconds = total % 60;

        System.out.println(total + " seconds = " + hours + "h " + minutes + "m " + seconds + "s");
    }
}
```

---

**14. Predict the output of the following program (without running it), then run it to check your answer.**

```java
public class Main {
    public static void main(String[] args) {
        int x = 5;
        int y = x++ + ++x;
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        int a = 10;
        a += 5;
        a -= 3;
        a *= 2;
        a /= 4;
        a %= 4;
        System.out.println("a = " + a);
    }
}
```

Expected output:

```
x = 7
y = 12
a = 2
```

**Solution:**

The program is the one given above. Trace:

- `x++` uses the current value 5, then x becomes 6.
- `++x` increments first (x becomes 7) and uses 7.
- So `y = 5 + 7 = 12`, and `x = 7`.
- For `a`: 10 -> 15 -> 12 -> 24 -> 6 -> 2.

---

**15. Write a Java program that reads a three-digit number and prints the sum of its digits and the number with its digits reversed (use only `/` and `%`).**

Expected output:

```
Input a three-digit number: 483

Sum of digits: 15
Reversed number: 384
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a three-digit number: ");
        int n = in.nextInt();

        int d1 = n / 100;
        int d2 = (n / 10) % 10;
        int d3 = n % 10;

        System.out.println("Sum of digits: " + (d1 + d2 + d3));
        System.out.println("Reversed number: " + (d3 * 100 + d2 * 10 + d1));
    }
}
```

---

**16. Write a Java program to find the value of the specified expressions.**

a) 17 % 5 + 3 * 2 &nbsp;&nbsp;&nbsp; b) 10 / 4 * 2.0 &nbsp;&nbsp;&nbsp; c) 10 / 4.0 * 2

d) 5 > 3 && 2 + 2 == 5 &nbsp;&nbsp;&nbsp; e) 2 + 3 * 4 - 8 / 3 % 2 &nbsp;&nbsp;&nbsp; f) -7 % 3

Expected output:

```
a) 8
b) 4.0
c) 5.0
d) false
e) 14
f) -1
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("a) " + (17 % 5 + 3 * 2));
        System.out.println("b) " + (10 / 4 * 2.0));
        System.out.println("c) " + (10 / 4.0 * 2));
        System.out.println("d) " + (5 > 3 && 2 + 2 == 5));
        System.out.println("e) " + (2 + 3 * 4 - 8 / 3 % 2));
        System.out.println("f) " + (-7 % 3));
    }
}
```

Notes: in (b), `10 / 4` is integer division (2) before it is multiplied by 2.0. In (e), `8 / 3` is 2, then `2 % 2` is 0, so the result is 2 + 12 - 0 = 14. In (f), the result of `%` takes the sign of the left operand.

---

## Part 6: Java Strings

**17. Write a Java program that reads a first name and a last name, then prints the full name and the initials.**

Expected output:

```
Input first name: Ahmed
Input last name: Ali

Full name: Ahmed Ali
Initials: A.A.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first name: ");
        String first = in.nextLine();
        System.out.print("Input last name: ");
        String last = in.nextLine();

        System.out.println("Full name: " + first + " " + last);
        System.out.println("Initials: " + first.charAt(0) + "." + last.charAt(0) + ".");
    }
}
```

---

**18. Write a Java program that reads a sentence and prints its length, its uppercase form, its lowercase form, the index of the word "Pro", and its first word.**

Expected output:

```
Input a sentence: Java Programming

Length: 16
Uppercase: JAVA PROGRAMMING
Lowercase: java programming
Index of "Pro": 5
First word: Java
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a sentence: ");
        String s = in.nextLine();

        System.out.println("Length: " + s.length());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());
        System.out.println("Index of \"Pro\": " + s.indexOf("Pro"));
        System.out.println("First word: " + s.substring(0, s.indexOf(' ')));
    }
}
```

---

**19. Write a Java program that reads an email address and prints the username and the domain. If the email does not contain '@', print an error message.**

Expected output:

```
Input email: ahmed@gmail.com

Username: ahmed
Domain: gmail.com
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input email: ");
        String email = in.nextLine();

        int at = email.indexOf('@');
        if (at == -1) {
            System.out.println("Invalid email");
        } else {
            System.out.println("Username: " + email.substring(0, at));
            System.out.println("Domain: " + email.substring(at + 1));
        }
    }
}
```

---

## Part 7: Java Math

**20. Write a Java program that reads three numbers and prints the maximum and the minimum of them using `Math.max()` and `Math.min()`.**

Expected output:

```
Input first number: 15
Input second number: 42
Input third number: 8

Maximum: 42
Minimum: 8
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first number: ");
        int a = in.nextInt();
        System.out.print("Input second number: ");
        int b = in.nextInt();
        System.out.print("Input third number: ");
        int c = in.nextInt();

        System.out.println("Maximum: " + Math.max(Math.max(a, b), c));
        System.out.println("Minimum: " + Math.min(Math.min(a, b), c));
    }
}
```

---

**21. Write a Java program that calculates compound interest. Read the principal P, the yearly rate r (in %) and the number of years t, then calculate the final amount using the formula below.**

Amount = P * (1 + r/100)^t

Expected output:

```
Input principal: 2000
Input rate (%): 10
Input years: 2

Final amount: 2420.00
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input principal: ");
        double p = in.nextDouble();
        System.out.print("Input rate (%): ");
        double r = in.nextDouble();
        System.out.print("Input years: ");
        double t = in.nextDouble();

        double amount = p * Math.pow(1 + r / 100, t);

        System.out.printf("Final amount: %.2f%n", amount);
    }
}
```

---

**22. Write a Java program that reads a decimal number and prints its absolute value, its rounded value, and its ceiling and floor.**

Expected output:

```
Input a decimal number: -7.46

Absolute: 7.46
Rounded: -7
Ceil: -7.0
Floor: -8.0
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a decimal number: ");
        double x = in.nextDouble();

        System.out.println("Absolute: " + Math.abs(x));
        System.out.println("Rounded: " + Math.round(x));
        System.out.println("Ceil: " + Math.ceil(x));
        System.out.println("Floor: " + Math.floor(x));
    }
}
```

---

## Part 8: Java Booleans

**23. Write a Java program that reads a person's age and prints `true` or `false` for each of the following conditions.**

- Can vote (18 or older)
- Teenager (between 13 and 19, inclusive)
- Senior (60 or older)
- Eligible for a special ticket (younger than 18 or 60 and older)

Expected output:

```
Input age: 20

Can vote: true
Teenager: false
Senior: false
Special ticket: false
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input age: ");
        int age = in.nextInt();

        boolean canVote = age >= 18;
        boolean teenager = age >= 13 && age <= 19;
        boolean senior = age >= 60;
        boolean special = age < 18 || age >= 60;

        System.out.println("Can vote: " + canVote);
        System.out.println("Teenager: " + teenager);
        System.out.println("Senior: " + senior);
        System.out.println("Special ticket: " + special);
    }
}
```

---

**24. Given `boolean a = true, b = false, c = true;`, predict the value of each expression (without running), then write a program to check your answers.**

1. `a && b`
2. `a || b`
3. `!a || b`
4. `a ^ c`
5. `(a && b) || c`
6. `a && (b || !c)`

Expected output:

```
1) false
2) true
3) false
4) false
5) true
6) false
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        boolean a = true, b = false, c = true;

        System.out.println("1) " + (a && b));
        System.out.println("2) " + (a || b));
        System.out.println("3) " + (!a || b));
        System.out.println("4) " + (a ^ c));
        System.out.println("5) " + ((a && b) || c));
        System.out.println("6) " + (a && (b || !c)));
    }
}
```

Notes: `^` (XOR) is true only when the two values are different, so `a ^ c` is false. In (6), `b || !c` is `false || false`, which is false.

---

## Part 9: Java If...Else

**25. Write a Java program that reads a student's score (0-100) and prints the grade according to the table below. If the score is outside 0-100, print an error message.**

| Score | Grade |
|-------|-------|
| 90 - 100 | A |
| 80 - 89 | B |
| 70 - 79 | C |
| 60 - 69 | D |
| below 60 | F |

Expected output:

```
Input score: 85

Grade: B
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input score: ");
        int score = in.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid score");
        } else if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}
```

---

**26. Write a Java program that reads a year and checks whether it is a leap year.**

A year is a leap year if it is divisible by 4, except century years (divisible by 100), which must also be divisible by 400.

Expected output:

```
Input a year: 2024

2024 is a leap year
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a year: ");
        int year = in.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }
    }
}
```

---

**27. Write a Java program that reads the purchase amount of a customer and calculates the final amount after a discount, according to the conditions below.**

- Amount of 1000 LE or more: 20% discount
- Amount of 500 LE or more: 10% discount
- Amount of 200 LE or more: 5% discount
- Otherwise: no discount

Expected output:

```
Input purchase amount: 750

Discount: 10%
Final amount: 675.00 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input purchase amount: ");
        double amount = in.nextDouble();

        int discount;
        if (amount >= 1000) {
            discount = 20;
        } else if (amount >= 500) {
            discount = 10;
        } else if (amount >= 200) {
            discount = 5;
        } else {
            discount = 0;
        }

        double finalAmount = amount - amount * discount / 100;

        System.out.println("Discount: " + discount + "%");
        System.out.printf("Final amount: %.2f LE.%n", finalAmount);
    }
}
```

---

## Part 10: Java Switch

**28. Write a Java program that reads a number from 1 to 7 and prints the name of the day using `switch` (assume the week starts on Saturday). Print "Invalid day number" for any other input.**

Expected output:

```
Input a day number (1-7): 3

Monday
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a day number (1-7): ");
        int day = in.nextInt();

        switch (day) {
            case 1:
                System.out.println("Saturday");
                break;
            case 2:
                System.out.println("Sunday");
                break;
            case 3:
                System.out.println("Monday");
                break;
            case 4:
                System.out.println("Tuesday");
                break;
            case 5:
                System.out.println("Wednesday");
                break;
            case 6:
                System.out.println("Thursday");
                break;
            case 7:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Invalid day number");
        }
    }
}
```

---

**29. Write a Java program that works as a simple calculator. Read two numbers and an operator (`+`, `-`, `*`, `/`) and print the result using `switch`. If the user divides by zero or enters another operator, print an error message.**

Expected output:

```
Input first number: 12
Input operator (+, -, *, /): /
Input second number: 4

12.0 / 4.0 = 3.0
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first number: ");
        double a = in.nextDouble();
        System.out.print("Input operator (+, -, *, /): ");
        char op = in.next().charAt(0);
        System.out.print("Input second number: ");
        double b = in.nextDouble();

        double result;
        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: division by zero");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("Error: invalid operator");
                return;
        }

        System.out.println(a + " " + op + " " + b + " = " + result);
    }
}
```

---

**30. Write a Java program that reads a vehicle code (`C` = Car, `B` = Bus, `T` = Truck, `M` = Motorbike) and prints the vehicle type and the toll fee using `switch`. The code must be accepted in both uppercase and lowercase.**

| Code | Vehicle | Toll fee |
|------|---------|----------|
| C | Car | 20 LE. |
| B | Bus | 35 LE. |
| T | Truck | 50 LE. |
| M | Motorbike | 10 LE. |

Expected output:

```
Input vehicle code (C, B, T, M): c

Car - toll fee: 20 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input vehicle code (C, B, T, M): ");
        char code = in.next().charAt(0);

        switch (code) {
            case 'C':
            case 'c':
                System.out.println("Car - toll fee: 20 LE.");
                break;
            case 'B':
            case 'b':
                System.out.println("Bus - toll fee: 35 LE.");
                break;
            case 'T':
            case 't':
                System.out.println("Truck - toll fee: 50 LE.");
                break;
            case 'M':
            case 'm':
                System.out.println("Motorbike - toll fee: 10 LE.");
                break;
            default:
                System.out.println("Invalid vehicle code");
        }
    }
}
```
