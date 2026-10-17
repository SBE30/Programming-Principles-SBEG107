# Java Practice Sheet: 30 Problem-Solving Questions

**Level:** same as Sheet 2 (Conditional Statements): multi-branch decisions, tiered calculations and input validation.

**Topics covered:** Syntax, Output, Comments, Variables, Data Types, Type Casting, Operators, Strings, Math, Booleans, If...Else, Switch

Each question is followed by its expected output and a full solution.

---

## Part 1: Operators, Type Casting and Variables

**1. The following program should read three numbers and print the largest one, but it contains 4 errors (syntax and logic). Find and fix them.**

```java
import java.util.Scanner

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first number: ");
        int a = in.nextInt();
        System.out.print("Input second number: ");
        int b = in.nextInt();
        System.out.print("Input third number: ");
        int c = in.nextInt();

        int max = a;
        if (b > max)
            max = b;
        else if (c > max);
            max = c;

        System.out.println("The largest number is " + max)
    }
}
```

Expected output:

```
Input first number: 5
Input second number: 10
Input third number: 20

The largest number is 20
```

**Solution:**

```java
import java.util.Scanner;                      // error 1: missing semicolon after the import

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first number: ");
        int a = in.nextInt();
        System.out.print("Input second number: ");
        int b = in.nextInt();
        System.out.print("Input third number: ");
        int c = in.nextInt();

        int max = a;
        if (b > max)
            max = b;
        if (c > max)                           // errors 3 and 4: "else if" must be a separate "if",
            max = c;                           // and the stray ";" made "max = c" run every time

        System.out.println("The largest number is " + max);   // error 2: missing semicolon
    }
}
```

Explanation:

- Errors 1 and 2 are syntax errors (missing semicolons), so the program does not compile.
- Error 3: with `else if`, `c` is never compared when `b > max` is true (for 5, 10, 20 the answer would be 10).
- Error 4: the semicolon after `else if (c > max);` ends the `if` with an empty statement, so `max = c;` always runs.

---

**2. Write a Java program that reads a number of seconds and converts it into days, hours, minutes and seconds.**

Expected output:

```
Input total seconds: 200000

200000 seconds = 2 days, 7 hours, 33 minutes, 20 seconds
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input total seconds: ");
        int total = in.nextInt();

        // peel off the largest unit first, then continue with the remainder
        int days = total / 86400;
        int rest = total % 86400;
        int hours = rest / 3600;
        rest = rest % 3600;
        int minutes = rest / 60;
        int seconds = rest % 60;

        System.out.println(total + " seconds = " + days + " days, " + hours + " hours, "
                + minutes + " minutes, " + seconds + " seconds");
    }
}
```

---

**3. Write a Java program that reads an amount of money (a whole number of LE) and prints the minimum number of notes needed to pay it. The available notes are 200, 100, 50, 20, 10, 5 and 1 LE. Print only the notes that are used. If the amount is not positive, print an error message.**

Expected output:

```
Input amount in LE: 275

200 LE x 1
50 LE x 1
20 LE x 1
5 LE x 1
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input amount in LE: ");
        int amount = in.nextInt();

        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            // count each note, then keep the remainder for the smaller notes
            int n200 = amount / 200;
            amount = amount % 200;
            int n100 = amount / 100;
            amount = amount % 100;
            int n50 = amount / 50;
            amount = amount % 50;
            int n20 = amount / 20;
            amount = amount % 20;
            int n10 = amount / 10;
            amount = amount % 10;
            int n5 = amount / 5;
            int n1 = amount % 5;

            if (n200 > 0) System.out.println("200 LE x " + n200);
            if (n100 > 0) System.out.println("100 LE x " + n100);
            if (n50 > 0) System.out.println("50 LE x " + n50);
            if (n20 > 0) System.out.println("20 LE x " + n20);
            if (n10 > 0) System.out.println("10 LE x " + n10);
            if (n5 > 0) System.out.println("5 LE x " + n5);
            if (n1 > 0) System.out.println("1 LE x " + n1);
        }
    }
}
```

---

**4. Write a Java program to calculate a parking fee. The user enters the hours and minutes spent in the garage. The first hour costs 5 LE, and every additional hour or part of an hour costs 3 LE. The maximum fee per day is 30 LE. If the total time is not positive, print an error message.**

Expected output:

```
Input hours: 2
Input minutes: 10

Billed hours: 3
Parking fee: 11 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input hours: ");
        int hours = in.nextInt();
        System.out.print("Input minutes: ");
        int minutes = in.nextInt();

        int totalMinutes = hours * 60 + minutes;

        if (totalMinutes <= 0) {
            System.out.println("Invalid time");
        } else {
            // a started hour is billed as a full hour, so round up (casting the double result to int)
            int billedHours = (int) Math.ceil(totalMinutes / 60.0);

            int fee = 5;
            if (billedHours > 1) {
                fee += (billedHours - 1) * 3;
            }
            if (fee > 30) {
                fee = 30;
            }

            System.out.println("Billed hours: " + billedHours);
            System.out.println("Parking fee: " + fee + " LE.");
        }
    }
}
```

---

**5. Write a Java program that reads a person's weight (kg) and height (cm), calculates the BMI, and prints the BMI category.**

BMI = weight / (height in meters)^2

| BMI | Category |
|-----|----------|
| below 18.5 | Underweight |
| 18.5 to less than 25 | Normal weight |
| 25 to less than 30 | Overweight |
| 30 or more | Obese |

Print an error message if the weight or the height is not positive.

Expected output:

```
Input weight in kg: 70
Input height in cm: 175

BMI: 22.86
Category: Normal weight
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input weight in kg: ");
        double weight = in.nextDouble();
        System.out.print("Input height in cm: ");
        double heightCm = in.nextDouble();

        if (weight <= 0 || heightCm <= 0) {
            System.out.println("Invalid input");
        } else {
            double meters = heightCm / 100;
            double bmi = weight / (meters * meters);

            System.out.printf("BMI: %.2f%n", bmi);

            if (bmi < 18.5) {
                System.out.println("Category: Underweight");
            } else if (bmi < 25) {
                System.out.println("Category: Normal weight");
            } else if (bmi < 30) {
                System.out.println("Category: Overweight");
            } else {
                System.out.println("Category: Obese");
            }
        }
    }
}
```

---

## Part 2: Java Strings

**6. Write a Java program that reads a password and prints its strength.**

- If the password contains a space, print "Invalid password: spaces are not allowed".
- **Strong:** at least 8 characters and contains at least one of the symbols `@`, `#` or `$`.
- **Medium:** at least 8 characters, but no symbol.
- **Weak:** otherwise.

Expected output:

```
Input password: java@2025

Password strength: Strong
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input password: ");
        String p = in.nextLine();

        boolean hasSymbol = p.contains("@") || p.contains("#") || p.contains("$");

        if (p.contains(" ")) {
            System.out.println("Invalid password: spaces are not allowed");
        } else if (p.length() >= 8 && hasSymbol) {
            System.out.println("Password strength: Strong");
        } else if (p.length() >= 8) {
            System.out.println("Password strength: Medium");
        } else {
            System.out.println("Password strength: Weak");
        }
    }
}
```

---

**7. Write a Java program that reads a word and checks whether it is a palindrome (ignoring case). The word must have exactly 5 letters, otherwise print an error message. Use `charAt` only (no loops, no reverse).**

Expected output:

```
Input a 5-letter word: Level

Level is a palindrome
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a 5-letter word: ");
        String word = in.next();
        String w = word.toLowerCase();

        if (w.length() != 5) {
            System.out.println("Error: the word must have exactly 5 letters");
        } else if (w.charAt(0) == w.charAt(4) && w.charAt(1) == w.charAt(3)) {
            System.out.println(word + " is a palindrome");
        } else {
            System.out.println(word + " is not a palindrome");
        }
    }
}
```

---

**8. Write a Java program that validates an email address using these rules, and prints the first rule that is broken (or "Valid email").**

1. It must contain an `@`.
2. It must contain only one `@`.
3. The username (before `@`) must not be empty.
4. The domain (after `@`) must contain a `.` that is neither the first nor the last character of the domain.

Expected output:

```
Input email: ahmed@gmail.com

Valid email
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input email: ");
        String email = in.next();

        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');

        if (at == -1) {
            System.out.println("Invalid email: '@' is missing");
        } else if (at != lastAt) {
            System.out.println("Invalid email: more than one '@'");
        } else if (at == 0) {
            System.out.println("Invalid email: username is empty");
        } else {
            String domain = email.substring(at + 1);
            int dot = domain.indexOf('.');

            if (dot <= 0 || dot == domain.length() - 1) {
                System.out.println("Invalid email: domain is not valid");
            } else {
                System.out.println("Valid email");
            }
        }
    }
}
```

---

**9. Write a Java program that reads a full name made of three names (first, middle and last) and prints it in the format `Last, F. M.`. If the user does not enter exactly three names, print an error message.**

Expected output:

```
Input full name: Ahmed Mohamed Ali

Ali, A. M.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input full name: ");
        String name = in.nextLine().trim();

        int firstSpace = name.indexOf(' ');
        int lastSpace = name.lastIndexOf(' ');

        // fewer than two spaces means fewer than three names
        if (firstSpace == -1 || firstSpace == lastSpace) {
            System.out.println("Error: please enter the first, middle and last name");
        } else {
            String first = name.substring(0, firstSpace);
            String middle = name.substring(firstSpace + 1, lastSpace);
            String last = name.substring(lastSpace + 1);

            System.out.println(last + ", " + first.charAt(0) + ". " + middle.charAt(0) + ".");
        }
    }
}
```

---

**10. Write a Java program that reads a time in 24-hour format `HH:MM` and prints it in 12-hour format with AM/PM. If the hour is not between 0 and 23 or the minutes are not between 0 and 59, print an error message.**

Examples: `15:45` -> `3:45 PM`, `00:30` -> `12:30 AM`, `12:05` -> `12:05 PM`

Expected output:

```
Input time (HH:MM): 15:45

3:45 PM
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input time (HH:MM): ");
        String time = in.next();

        int colon = time.indexOf(':');
        int hour = Integer.parseInt(time.substring(0, colon));
        int minute = Integer.parseInt(time.substring(colon + 1));

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time");
        } else {
            String period = (hour >= 12) ? "PM" : "AM";

            int hour12 = hour % 12;
            if (hour12 == 0) {
                hour12 = 12;          // midnight and noon are shown as 12
            }

            System.out.printf("%d:%02d %s%n", hour12, minute, period);
        }
    }
}
```

---

## Part 3: Java Math

**11. Write a Java program that solves the quadratic equation ax^2 + bx + c = 0. Read a, b and c, then print the roots:**

- If `a = 0`, print "Not a quadratic equation".
- If the discriminant (b^2 - 4ac) is positive, print two real roots.
- If it is zero, print one root.
- If it is negative, print "No real roots".

Expected output:

```
Input a: 1
Input b: -3
Input c: 2

Two real roots: x1 = 2.00, x2 = 1.00
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a: ");
        double a = in.nextDouble();
        System.out.print("Input b: ");
        double b = in.nextDouble();
        System.out.print("Input c: ");
        double c = in.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
        } else {
            double d = b * b - 4 * a * c;

            if (d > 0) {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.printf("Two real roots: x1 = %.2f, x2 = %.2f%n", x1, x2);
            } else if (d == 0) {
                double x = -b / (2 * a);
                System.out.printf("One root: x = %.2f%n", x);
            } else {
                System.out.println("No real roots");
            }
        }
    }
}
```

---

**12. Write a Java program that reads a circle (center coordinates and radius) and a point, then prints whether the point is inside the circle, on the circle, or outside the circle. Print an error message if the radius is not positive.**

Expected output:

```
Input center x: 1
Input center y: 1
Input radius: 5
Input point x: 4
Input point y: 5

Distance from center: 5.00
The point is on the circle
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input center x: ");
        double cx = in.nextDouble();
        System.out.print("Input center y: ");
        double cy = in.nextDouble();
        System.out.print("Input radius: ");
        double r = in.nextDouble();
        System.out.print("Input point x: ");
        double px = in.nextDouble();
        System.out.print("Input point y: ");
        double py = in.nextDouble();

        if (r <= 0) {
            System.out.println("Invalid radius");
        } else {
            double dist = Math.sqrt(Math.pow(px - cx, 2) + Math.pow(py - cy, 2));

            System.out.printf("Distance from center: %.2f%n", dist);

            if (dist < r) {
                System.out.println("The point is inside the circle");
            } else if (dist == r) {
                System.out.println("The point is on the circle");
            } else {
                System.out.println("The point is outside the circle");
            }
        }
    }
}
```

---

**13. Write a Java program that reads the three sides of a triangle (integers) and prints whether it is a valid triangle. If it is valid, print its type (equilateral, isosceles or scalene) and whether it is right-angled.**

A triangle is valid if all sides are positive and the sum of any two sides is greater than the third side.

Expected output:

```
Input first side: 3
Input second side: 4
Input third side: 5

Scalene triangle
It is a right-angled triangle
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input first side: ");
        int a = in.nextInt();
        System.out.print("Input second side: ");
        int b = in.nextInt();
        System.out.print("Input third side: ");
        int c = in.nextInt();

        boolean valid = a > 0 && b > 0 && c > 0
                && a + b > c && a + c > b && b + c > a;

        if (!valid) {
            System.out.println("Not a valid triangle");
        } else {
            if (a == b && b == c) {
                System.out.println("Equilateral triangle");
            } else if (a == b || a == c || b == c) {
                System.out.println("Isosceles triangle");
            } else {
                System.out.println("Scalene triangle");
            }

            // Pythagoras: the square of the longest side equals the sum of the other two squares
            int longest = Math.max(a, Math.max(b, c));
            if (a * a + b * b + c * c == 2 * longest * longest) {
                System.out.println("It is a right-angled triangle");
            } else {
                System.out.println("It is not a right-angled triangle");
            }
        }
    }
}
```

---

**14. Write a Java program to calculate a taxi fare. The distance (in km) is rounded up to the next whole kilometer, then:**

- First 2 km: flat fare of 10 LE.
- Next 8 km (km 3 to 10): 3.5 LE per km.
- Above 10 km: 2.5 LE per km.

Print an error message if the distance is not positive.

Expected output:

```
Input distance in km: 12.3

Billed distance: 13 km
Fare: 45.50 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input distance in km: ");
        double distance = in.nextDouble();

        if (distance <= 0) {
            System.out.println("Invalid distance");
        } else {
            int km = (int) Math.ceil(distance);
            double fare;

            if (km <= 2) {
                fare = 10;
            } else if (km <= 10) {
                fare = 10 + (km - 2) * 3.5;
            } else {
                fare = 10 + 8 * 3.5 + (km - 10) * 2.5;
            }

            System.out.println("Billed distance: " + km + " km");
            System.out.printf("Fare: %.2f LE.%n", fare);
        }
    }
}
```

---

**15. Write a Java program that simulates a dice game. Generate two random dice (1 to 6) using `Math.random()`, print them with their sum, and print the result:**

- Both dice are 1: "Snake eyes".
- Both dice are equal (but not both 1): "Double".
- The sum is 7 or 11: "Lucky sum".
- Otherwise: "Try again".

Possible output (the numbers change on every run):

```
Dice 1: 3
Dice 2: 4
Sum: 7
Lucky sum
```

**Solution:**

```java
public class Main {
    public static void main(String[] args) {
        // Math.random() gives 0.0 <= x < 1.0, so x * 6 gives 0..5.99 and casting to int gives 0..5
        int d1 = (int) (Math.random() * 6) + 1;
        int d2 = (int) (Math.random() * 6) + 1;
        int sum = d1 + d2;

        System.out.println("Dice 1: " + d1);
        System.out.println("Dice 2: " + d2);
        System.out.println("Sum: " + sum);

        if (d1 == 1 && d2 == 1) {
            System.out.println("Snake eyes");
        } else if (d1 == d2) {
            System.out.println("Double");
        } else if (sum == 7 || sum == 11) {
            System.out.println("Lucky sum");
        } else {
            System.out.println("Try again");
        }
    }
}
```

---

## Part 4: Java Booleans and If...Else

**16. Write a Java program that reads a year and checks whether it is a leap year. Print the reason as well. Print an error message if the year is not positive.**

- Divisible by 400: leap year.
- Divisible by 100 (but not by 400): not a leap year.
- Divisible by 4 (but not by 100): leap year.
- Otherwise: not a leap year.

Expected output:

```
Input a year: 1900

1900 is not a leap year (century year not divisible by 400)
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a year: ");
        int year = in.nextInt();

        if (year <= 0) {
            System.out.println("Invalid year");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a leap year (divisible by 400)");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a leap year (century year not divisible by 400)");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a leap year (divisible by 4)");
        } else {
            System.out.println(year + " is not a leap year (not divisible by 4)");
        }
    }
}
```

---

**17. Write a Java program to input the water consumption (in cubic meters) and calculate the total water bill according to the given conditions:**

- For the first 10 m3: 2.00 LE per m3
- For the next 20 m3: 3.50 LE per m3
- For consumption above 30 m3: 5.00 LE per m3
- A fixed service fee of 15 LE is added to the bill
- A tax of 10% is added to the total (water charge + service fee)

Expected output:

```
Input water consumption in m3: 25

Water charge: 72.50 LE.
Service fee: 15.00 LE.
Tax: 8.75 LE.
Total bill: 96.25 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input water consumption in m3: ");
        int units = in.nextInt();

        double charge;
        if (units <= 10) {
            charge = units * 2.0;
        } else if (units <= 30) {
            charge = 10 * 2.0 + (units - 10) * 3.5;
        } else {
            charge = 10 * 2.0 + 20 * 3.5 + (units - 30) * 5.0;
        }

        double fee = 15;
        double tax = (charge + fee) * 0.10;
        double total = charge + fee + tax;

        System.out.printf("Water charge: %.2f LE.%n", charge);
        System.out.printf("Service fee: %.2f LE.%n", fee);
        System.out.printf("Tax: %.2f LE.%n", tax);
        System.out.printf("Total bill: %.2f LE.%n", total);
    }
}
```

---

**18. Write a Java program that reads an integer and prints:**

- its sign (Positive, Negative or Zero),
- its parity (Even or Odd),
- if the number is positive: whether it is divisible by both 3 and 5, by 3 only, by 5 only, or by neither.

Expected output:

```
Input an integer: 45

Sign: Positive
Parity: Odd
Divisibility: Divisible by both 3 and 5
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input an integer: ");
        int n = in.nextInt();

        if (n > 0) {
            System.out.println("Sign: Positive");
        } else if (n < 0) {
            System.out.println("Sign: Negative");
        } else {
            System.out.println("Sign: Zero");
        }

        // n % 2 != 0 also works for negative numbers (-3 % 2 is -1)
        System.out.println("Parity: " + (n % 2 == 0 ? "Even" : "Odd"));

        if (n > 0) {
            boolean by3 = n % 3 == 0;
            boolean by5 = n % 5 == 0;

            if (by3 && by5) {
                System.out.println("Divisibility: Divisible by both 3 and 5");
            } else if (by3) {
                System.out.println("Divisibility: Divisible by 3 only");
            } else if (by5) {
                System.out.println("Divisibility: Divisible by 5 only");
            } else {
                System.out.println("Divisibility: Not divisible by 3 or 5");
            }
        } else {
            System.out.println("Divisibility: not checked for non-positive numbers");
        }
    }
}
```

---

**19. Write a Java program that finds the median (the middle value) of three numbers given by the user, without sorting them.**

Expected output:

```
Input first number: 12
Input second number: 5
Input third number: 9

The median is 9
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

        int median;
        // a number is the median if it lies between the other two (in either order)
        if ((a >= b && a <= c) || (a <= b && a >= c)) {
            median = a;
        } else if ((b >= a && b <= c) || (b <= a && b >= c)) {
            median = b;
        } else {
            median = c;
        }

        System.out.println("The median is " + median);
    }
}
```

---

**20. Write a Java program that reads a date (day, month, year) and checks whether it is a valid date. Consider the number of days in each month and leap years.**

Expected output:

```
Input day: 29
Input month: 2
Input year: 2023

29/02/2023 is NOT a valid date
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input day: ");
        int day = in.nextInt();
        System.out.print("Input month: ");
        int month = in.nextInt();
        System.out.print("Input year: ");
        int year = in.nextInt();

        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;

        int maxDays;
        if (month == 2) {
            maxDays = leap ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else {
            maxDays = 31;
        }

        boolean valid = year > 0 && month >= 1 && month <= 12 && day >= 1 && day <= maxDays;

        if (valid) {
            System.out.printf("%02d/%02d/%d is a valid date%n", day, month, year);
        } else {
            System.out.printf("%02d/%02d/%d is NOT a valid date%n", day, month, year);
        }
    }
}
```

---

**21. Write a Java program that decides the scholarship of a student. Read the GPA (0.0 to 4.0), the monthly family income (LE), the age, and whether the student has a recommendation letter (true/false).**

- **Full scholarship:** GPA of 3.5 or more, income below 5000, and (age 25 or younger, or has a recommendation letter).
- **Half scholarship:** GPA of 3.0 or more and income below 8000 (if not eligible for a full scholarship).
- **No scholarship:** otherwise.

Print an error message if the GPA is outside 0.0 - 4.0.

Expected output:

```
Input GPA: 3.6
Input monthly family income: 4500
Input age: 27
Has recommendation letter (true/false): true

Full scholarship
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input GPA: ");
        double gpa = in.nextDouble();
        System.out.print("Input monthly family income: ");
        int income = in.nextInt();
        System.out.print("Input age: ");
        int age = in.nextInt();
        System.out.print("Has recommendation letter (true/false): ");
        boolean hasLetter = in.nextBoolean();

        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("Invalid GPA");
        } else if (gpa >= 3.5 && income < 5000 && (age <= 25 || hasLetter)) {
            System.out.println("Full scholarship");
        } else if (gpa >= 3.0 && income < 8000) {
            System.out.println("Half scholarship");
        } else {
            System.out.println("No scholarship");
        }
    }
}
```

---

**22. Write a Java program for the game Rock-Paper-Scissors. Each player enters `R` (rock), `P` (paper) or `S` (scissors), in uppercase or lowercase. Print "Player 1 wins", "Player 2 wins" or "It's a draw". If any input is not valid, print an error message.**

(Rock beats scissors, scissors beat paper, paper beats rock.)

Expected output:

```
Input player 1 choice (R, P, S): R
Input player 2 choice (R, P, S): s

Player 1 wins
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input player 1 choice (R, P, S): ");
        char a = Character.toUpperCase(in.next().charAt(0));
        System.out.print("Input player 2 choice (R, P, S): ");
        char b = Character.toUpperCase(in.next().charAt(0));

        boolean valid = (a == 'R' || a == 'P' || a == 'S')
                && (b == 'R' || b == 'P' || b == 'S');

        if (!valid) {
            System.out.println("Invalid choice");
        } else if (a == b) {
            System.out.println("It's a draw");
        } else if ((a == 'R' && b == 'S') || (a == 'S' && b == 'P') || (a == 'P' && b == 'R')) {
            System.out.println("Player 1 wins");
        } else {
            System.out.println("Player 2 wins");
        }
    }
}
```

---

**23. Write a Java program that reads two intervals on the number line, [a, b] and [c, d], and prints their overlap. If an interval is invalid (start greater than end), print an error message. If the intervals share only one point, say so. Use `Math.max` and `Math.min`.**

Expected output:

```
Input start of first interval: 1
Input end of first interval: 5
Input start of second interval: 3
Input end of second interval: 8

Overlap: [3, 5]
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input start of first interval: ");
        int a = in.nextInt();
        System.out.print("Input end of first interval: ");
        int b = in.nextInt();
        System.out.print("Input start of second interval: ");
        int c = in.nextInt();
        System.out.print("Input end of second interval: ");
        int d = in.nextInt();

        if (a > b || c > d) {
            System.out.println("Invalid interval");
        } else {
            // the overlap starts at the later start and ends at the earlier end
            int start = Math.max(a, c);
            int end = Math.min(b, d);

            if (start < end) {
                System.out.println("Overlap: [" + start + ", " + end + "]");
            } else if (start == end) {
                System.out.println("The intervals touch at a single point: " + start);
            } else {
                System.out.println("No overlap");
            }
        }
    }
}
```

---

## Part 5: Java Switch

**24. Write a Java program that reads a month number and a year, then prints the name of the month and its number of days (using `switch`). Consider leap years for February. Print "Invalid month" for any other month number.**

Expected output:

```
Input a month number: 2
Input a year: 2024

February 2024 has 29 days
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a month number: ");
        int month = in.nextInt();
        System.out.print("Input a year: ");
        int year = in.nextInt();

        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;

        int days;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                break;
            case 2:
                days = leap ? 29 : 28;
                break;
            default:
                System.out.println("Invalid month");
                return;
        }

        String name;
        switch (month) {
            case 1: name = "January"; break;
            case 2: name = "February"; break;
            case 3: name = "March"; break;
            case 4: name = "April"; break;
            case 5: name = "May"; break;
            case 6: name = "June"; break;
            case 7: name = "July"; break;
            case 8: name = "August"; break;
            case 9: name = "September"; break;
            case 10: name = "October"; break;
            case 11: name = "November"; break;
            default: name = "December"; break;   // only month 12 is left at this point
        }

        System.out.println(name + " " + year + " has " + days + " days");
    }
}
```

---

**25. Write a Java program that shows a unit-conversion menu, reads the user's choice and a value, and prints the converted value using `switch`.**

1. Celsius to Fahrenheit (F = C * 9/5 + 32)
2. Kilometers to miles (1 km = 0.621371 mile)
3. Kilograms to pounds (1 kg = 2.20462 lb)

For choices 2 and 3, a negative value is an error. For any other choice, print "Invalid choice".

Expected output:

```
1. Celsius to Fahrenheit
2. Kilometers to miles
3. Kilograms to pounds
Input your choice: 2
Input value: 10

10.0 km = 6.21 miles
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Kilometers to miles");
        System.out.println("3. Kilograms to pounds");
        System.out.print("Input your choice: ");
        int choice = in.nextInt();
        System.out.print("Input value: ");
        double v = in.nextDouble();

        switch (choice) {
            case 1:
                System.out.printf("%.1f C = %.1f F%n", v, v * 9 / 5 + 32);
                break;
            case 2:
                if (v < 0) {
                    System.out.println("Error: distance cannot be negative");
                } else {
                    System.out.printf("%.1f km = %.2f miles%n", v, v * 0.621371);
                }
                break;
            case 3:
                if (v < 0) {
                    System.out.println("Error: weight cannot be negative");
                } else {
                    System.out.printf("%.1f kg = %.2f lb%n", v, v * 2.20462);
                }
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
```

---

**26. Write a Java program to calculate a shipping cost. Read the package weight (kg) and the delivery zone: `L` (Local), `N` (National) or `I` (International), in uppercase or lowercase. Use `switch` for the zone.**

| Zone | Up to 1 kg | Up to 5 kg | Each extra kg above 5 kg (rounded up) |
|------|-----------|-----------|--------------------------------------|
| L | 20 LE | 35 LE | 5 LE |
| N | 30 LE | 50 LE | 7 LE |
| I | 100 LE | 180 LE | 20 LE |

Print an error message if the weight is not positive or the zone is not valid.

Expected output:

```
Input weight (kg): 7.2
Input zone (L = Local, N = National, I = International): N

Shipping cost: 71 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input weight (kg): ");
        double weight = in.nextDouble();
        System.out.print("Input zone (L = Local, N = National, I = International): ");
        char zone = Character.toUpperCase(in.next().charAt(0));

        if (weight <= 0) {
            System.out.println("Invalid weight");
            return;
        }

        int upTo1, upTo5, perExtra;
        switch (zone) {
            case 'L':
                upTo1 = 20; upTo5 = 35; perExtra = 5;
                break;
            case 'N':
                upTo1 = 30; upTo5 = 50; perExtra = 7;
                break;
            case 'I':
                upTo1 = 100; upTo5 = 180; perExtra = 20;
                break;
            default:
                System.out.println("Invalid zone");
                return;
        }

        int cost;
        if (weight <= 1) {
            cost = upTo1;
        } else if (weight <= 5) {
            cost = upTo5;
        } else {
            int extraKg = (int) Math.ceil(weight - 5);
            cost = upTo5 + extraKg * perExtra;
        }

        System.out.println("Shipping cost: " + cost + " LE.");
    }
}
```

---

**27. Write a Java program that simulates an ATM. The account balance is 5000 LE. Show a menu (1 = Check balance, 2 = Withdraw, 3 = Deposit), read the choice and process it using `switch`.**

- **Withdraw:** the amount must be a positive multiple of 50, at most 3000 LE per transaction, and not more than the balance. Print the matching error message otherwise.
- **Deposit:** the amount must be positive.
- Any other choice: print "Invalid choice".

Expected output:

```
1. Check balance
2. Withdraw
3. Deposit
Input your choice: 2
Input amount: 1200

Please take your cash: 1200 LE.
New balance: 3800 LE.
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int balance = 5000;

        System.out.println("1. Check balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.print("Input your choice: ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Your balance is " + balance + " LE.");
                break;
            case 2:
                System.out.print("Input amount: ");
                int amount = in.nextInt();

                if (amount <= 0 || amount % 50 != 0) {
                    System.out.println("Error: amount must be a positive multiple of 50");
                } else if (amount > 3000) {
                    System.out.println("Error: maximum withdrawal per transaction is 3000 LE");
                } else if (amount > balance) {
                    System.out.println("Error: insufficient balance");
                } else {
                    balance -= amount;
                    System.out.println("Please take your cash: " + amount + " LE.");
                    System.out.println("New balance: " + balance + " LE.");
                }
                break;
            case 3:
                System.out.print("Input amount: ");
                int deposit = in.nextInt();

                if (deposit <= 0) {
                    System.out.println("Error: amount must be positive");
                } else {
                    balance += deposit;
                    System.out.println("New balance: " + balance + " LE.");
                }
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
```

---

**28. Write a Java program that reads a number from 0 to 99 and prints it in English words (for example 42 -> `forty-two`). Use `switch` statements. Print an error message for numbers outside the range.**

Expected output:

```
Input a number (0-99): 42

forty-two
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input a number (0-99): ");
        int n = in.nextInt();

        if (n < 0 || n > 99) {
            System.out.println("Invalid number");
            return;
        }

        String ones;
        switch (n % 10) {
            case 1: ones = "one"; break;
            case 2: ones = "two"; break;
            case 3: ones = "three"; break;
            case 4: ones = "four"; break;
            case 5: ones = "five"; break;
            case 6: ones = "six"; break;
            case 7: ones = "seven"; break;
            case 8: ones = "eight"; break;
            case 9: ones = "nine"; break;
            default: ones = ""; break;
        }

        if (n == 0) {
            System.out.println("zero");
        } else if (n < 10) {
            System.out.println(ones);
        } else if (n < 20) {
            String teen;
            switch (n) {
                case 10: teen = "ten"; break;
                case 11: teen = "eleven"; break;
                case 12: teen = "twelve"; break;
                case 13: teen = "thirteen"; break;
                case 14: teen = "fourteen"; break;
                case 15: teen = "fifteen"; break;
                case 16: teen = "sixteen"; break;
                case 17: teen = "seventeen"; break;
                case 18: teen = "eighteen"; break;
                default: teen = "nineteen"; break;
            }
            System.out.println(teen);
        } else {
            String tens;
            switch (n / 10) {
                case 2: tens = "twenty"; break;
                case 3: tens = "thirty"; break;
                case 4: tens = "forty"; break;
                case 5: tens = "fifty"; break;
                case 6: tens = "sixty"; break;
                case 7: tens = "seventy"; break;
                case 8: tens = "eighty"; break;
                default: tens = "ninety"; break;
            }
            // add a hyphen and the ones word only when the ones digit is not zero
            System.out.println(ones.isEmpty() ? tens : tens + "-" + ones);
        }
    }
}
```

---

**29. Write a Java program that reads today's day number (1 = Saturday, 2 = Sunday, ..., 7 = Friday) and a number of days N, then prints the name of the day after N days (using `switch`). Print an error message if the day number is not between 1 and 7 or if N is negative.**

Expected output:

```
Input today's day number (1-7): 3
Input number of days: 10

After 10 days it will be Thursday
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input today's day number (1-7): ");
        int today = in.nextInt();
        System.out.print("Input number of days: ");
        int n = in.nextInt();

        if (today < 1 || today > 7 || n < 0) {
            System.out.println("Invalid input");
            return;
        }

        // move forward n days and wrap around the week using %
        int target = (today - 1 + n) % 7 + 1;

        String name;
        switch (target) {
            case 1: name = "Saturday"; break;
            case 2: name = "Sunday"; break;
            case 3: name = "Monday"; break;
            case 4: name = "Tuesday"; break;
            case 5: name = "Wednesday"; break;
            case 6: name = "Thursday"; break;
            default: name = "Friday"; break;    // only 7 is left
        }

        System.out.println("After " + n + " days it will be " + name);
    }
}
```

---

**30. Write a Java program that reads a course letter grade (`A+`, `A`, `A-`, `B+`, `B`, `B-`, `C+`, `C`, `C-`, `D+`, `D`, `F`, in uppercase or lowercase) and the credit hours of the course (1 to 6), then prints the grade points and the quality points (grade points x credit hours). Use `switch` on the grade string.**

| Grade | Points | Grade | Points |
|-------|--------|-------|--------|
| A+, A | 4.0 | C+ | 2.3 |
| A- | 3.7 | C | 2.0 |
| B+ | 3.3 | C- | 1.7 |
| B | 3.0 | D+ | 1.3 |
| B- | 2.7 | D | 1.0 |
| | | F | 0.0 |

Print an error message for an invalid grade or invalid credit hours.

Expected output:

```
Input letter grade: B+
Input credit hours: 3

Grade points: 3.3
Quality points: 9.90
```

**Solution:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Input letter grade: ");
        String grade = in.next().toUpperCase();

        double points;
        switch (grade) {
            case "A+":
            case "A":
                points = 4.0;
                break;
            case "A-":
                points = 3.7;
                break;
            case "B+":
                points = 3.3;
                break;
            case "B":
                points = 3.0;
                break;
            case "B-":
                points = 2.7;
                break;
            case "C+":
                points = 2.3;
                break;
            case "C":
                points = 2.0;
                break;
            case "C-":
                points = 1.7;
                break;
            case "D+":
                points = 1.3;
                break;
            case "D":
                points = 1.0;
                break;
            case "F":
                points = 0.0;
                break;
            default:
                System.out.println("Invalid grade");
                return;
        }

        System.out.print("Input credit hours: ");
        int hours = in.nextInt();

        if (hours < 1 || hours > 6) {
            System.out.println("Invalid credit hours");
            return;
        }

        System.out.println("Grade points: " + points);
        System.out.printf("Quality points: %.2f%n", points * hours);
    }
}
```
