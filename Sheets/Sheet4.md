# Sheet 4: Methods

## 1. Meters to feet and inches

**Question:**

Write a method that will receive as an input a length in meter, and will return the length in both foot and inch. Write a script to call the developed function.
(Hint: 1 foot = 0.3048 m and 1 inch = 0.0254 m).

**Expected output:**

```
Input a length in meters: 1
Feet: 3.2808, Inches: 39.3701
```

**Answer:**

```java
public static double[] Q_1(double meters) {
    return new double[] { meters / 0.3048, meters / 0.0254 };
}
```

---

## 2. Middle character of a string

**Question:**

Write a Java method to display the middle character of a string.
a) If the length of the string is odd there will be one middle character.
b) If the length of the string is even there will be two middle characters.

**Expected output:**

```
Input a string: 350
The middle character in the string: 5
```

**Answer:**

```java
public static String Q_2(String s) {
    int len = s.length();
    if (len == 0) {
        return "";
    }
    int mid = len / 2;
    if (len % 2 == 1) {
        return s.substring(mid, mid + 1);
    }
    return s.substring(mid - 1, mid + 1);
}
```

---

## 3. Count vowels

**Question:**

Write a Java method to count all vowels in a string.

**Expected output:**

```
Input the string: w3resource
Number of Vowels in the string: 4
```

**Answer:**

```java
public static int Q_3(String s) {
    int count = 0;
    s = s.toLowerCase();
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
            count++;
        }
    }
    return count;
}
```

---

## 4. Count words

**Question:**

Write a Java method to count all words in a string.

**Expected output:**

```
Input the string: The quick brown fox jumps over the lazy dog.
Number of words in the string: 9
```

**Answer:**

```java
public static int Q_4(String s) {
    int count = 0;
    boolean inWord = false;
    for (int i = 0; i < s.length(); i++) {
        if (s.charAt(i) != ' ') {
            if (!inWord) {
                count++;
                inWord = true;
            }
        } else {
            inWord = false;
        }
    }
    return count;
}
```

---

## 5. Sum of digits

**Question:**

Write a Java method to compute the sum of the digits in an integer.

**Expected output:**

```
Input an integer: 25
The sum is 7
```

**Answer:**

```java
public static int Q_5(int number) {
    number = Math.abs(number);
    int sum = 0;
    while (number != 0) {
        sum += number % 10;
        number /= 10;
    }
    return sum;
}
```

---

## 6. Future investment value

**Question:**

Write a Java method to compute the future investment value at a given interest rate for a specified number of years.

**Expected output:**

```
Input the investment amount: 1000
Input the rate of interest: 10
Input number of years: 5
Years  Future Value
1      1104.71
2      1220.39
3      1348.18
4      1489.35
5      1645.31
```

**Answer:**

```java
public static void Q_6(double amount, double ratePercent, int years) {
    double monthly = ratePercent / 100 / 12;
    System.out.println("Years  Future Value");
    for (int y = 1; y <= years; y++) {
        double fv = amount * Math.pow(1 + monthly, y * 12);
        System.out.printf("%d      %.2f%n", y, fv);
    }
}
```

---

## 7. Valid password

**Question:**

Write a Java method to check whether a string is a valid password.
Password rules:
- A password must have at least ten characters.
- A password consists of only letters and digits.
- A password must contain at least two digits.

**Expected output:**

```
Input a password: abcd123456
Password is valid: abcd123456
```

**Answer:**

```java
public static boolean Q_7(String password) {
    if (password.length() < 10) {
        return false;
    }
    int digits = 0;
    for (int i = 0; i < password.length(); i++) {
        char c = password.charAt(i);
        if (c >= '0' && c <= '9') {
            digits++;
        } else if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
            return false;
        }
    }
    return digits >= 2;
}
```

---

## 8. Midpoint of three integers

**Question:**

Write a Java method that accepts three integers and returns true if one of them is the middle point between the other two integers, otherwise false.

**Expected output:**

```
Input the first number: 2
Input the second number: 4
Input the third number: 6
Check whether the three said numbers has a midpoint! true
```

**Answer:**

```java
public static boolean Q_8(int a, int b, int c) {
    return 2 * a == b + c || 2 * b == a + c || 2 * c == a + b;
}
```

---

## Complete program

```java
import java.util.Scanner;

public class Sheet4 {

    public static double[] Q_1(double meters) {
        return new double[] { meters / 0.3048, meters / 0.0254 };
    }

    public static String Q_2(String s) {
        int len = s.length();
        if (len == 0) {
            return "";
        }
        int mid = len / 2;
        if (len % 2 == 1) {
            return s.substring(mid, mid + 1);
        }
        return s.substring(mid - 1, mid + 1);
    }

    public static int Q_3(String s) {
        int count = 0;
        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    public static int Q_4(String s) {
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }

    public static int Q_5(int number) {
        number = Math.abs(number);
        int sum = 0;
        while (number != 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void Q_6(double amount, double ratePercent, int years) {
        double monthly = ratePercent / 100 / 12;
        System.out.println("Years  Future Value");
        for (int y = 1; y <= years; y++) {
            double fv = amount * Math.pow(1 + monthly, y * 12);
            System.out.printf("%d      %.2f%n", y, fv);
        }
    }

    public static boolean Q_7(String password) {
        if (password.length() < 10) {
            return false;
        }
        int digits = 0;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= '0' && c <= '9') {
                digits++;
            } else if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                return false;
            }
        }
        return digits >= 2;
    }

    public static boolean Q_8(int a, int b, int c) {
        return 2 * a == b + c || 2 * b == a + c || 2 * c == a + b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input a length in meters: ");
        double[] r = Q_1(input.nextDouble());
        System.out.printf("Feet: %.4f, Inches: %.4f%n", r[0], r[1]);
        input.nextLine();

        System.out.print("Input a string: ");
        System.out.println("The middle character in the string: " + Q_2(input.nextLine()));

        System.out.print("Input the string: ");
        System.out.println("Number of Vowels in the string: " + Q_3(input.nextLine()));

        System.out.print("Input the string: ");
        System.out.println("Number of words in the string: " + Q_4(input.nextLine()));

        System.out.print("Input an integer: ");
        System.out.println("The sum is " + Q_5(input.nextInt()));

        System.out.print("Input the investment amount: ");
        double amount = input.nextDouble();
        System.out.print("Input the rate of interest: ");
        double rate = input.nextDouble();
        System.out.print("Input number of years: ");
        int years = input.nextInt();
        Q_6(amount, rate, years);
        input.nextLine();

        System.out.print("Input a password: ");
        String password = input.nextLine();
        if (Q_7(password)) {
            System.out.println("Password is valid: " + password);
        } else {
            System.out.println("Password is invalid: " + password);
        }

        System.out.print("Input the first number: ");
        int a = input.nextInt();
        System.out.print("Input the second number: ");
        int b = input.nextInt();
        System.out.print("Input the third number: ");
        int c = input.nextInt();
        System.out.println("Check whether the three said numbers has a midpoint! " + Q_8(a, b, c));

        input.close();
    }
}
```
