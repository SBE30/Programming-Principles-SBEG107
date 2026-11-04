# Sheet 4: Methods (CMP1242 – Basic Programming)

All solutions were compiled and tested (Java 21). Each method is named `Q_n` to match your file.

---

## Q1. Meters → feet and inches

**Question:** Write a method that receives a length in meters and returns the length in both feet and inches. Write a script to call it. (1 foot = 0.3048 m, 1 inch = 0.0254 m)

```java
public static double[] Q_1(double meters) {
    return new double[] { meters / 0.3048, meters / 0.0254 };
}
```

Calling it:

```java
double[] r = Q_1(1);
System.out.printf("%.4f ft, %.4f in%n", r[0], r[1]);   // 3.2808 ft, 39.3701 in
```

A method can return only one value, so the two results are packed into an array: `[0]` is feet, `[1]` is inches.

---

## Q2. Middle character(s) of a string

**Question:** Display the middle character of a string.

**Expected output:**
```
Input a string: 350
The middle character in the string: 5
```

> ⚠️ The sheet's text has odd/even **swapped**. Its own example (`350`, length 3 → `5`) shows that an **odd** length gives **one** middle character and an **even** length gives **two**. The solution follows the example.

```java
public static String Q_2(String s) {
    int len = s.length();
    if (len == 0) return "";
    int mid = len / 2;
    if (len % 2 == 1) {
        return s.substring(mid, mid + 1);      // odd  -> one char
    }
    return s.substring(mid - 1, mid + 1);      // even -> two chars
}
```

Tests: `Q_2("350")` → `5`, `Q_2("abcd")` → `bc`, `Q_2("a")` → `a`.

---

## Q3. Count vowels

**Question:** Count all vowels in a string.

**Expected output:**
```
Input the string: w3resource
Number of Vowels in the string: 4
```

> ⚠️ In your file, `Q_3` was an exact copy of the word-count method (`Q_4`). This is the real vowel counter.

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

Test: `Q_3("w3resource")` → `4` (e, o, u, e).

---

## Q4. Count words

**Question:** Count all words in a string.

**Expected output:**
```
Input the string: The quick brown fox jumps over the lazy dog.
Number of words in the string: 9
```

Your version counted spaces that follow a non-space. It starts at `count = 1`, so it gives wrong results for a string with a trailing space (`"hi "` → 2) or a string of only spaces (`"   "` → 1). The fix is to count the start of each word instead:

```java
public static int Q_4(String s) {
    int count = 0;
    boolean inWord = false;
    for (int i = 0; i < s.length(); i++) {
        if (s.charAt(i) != ' ') {
            if (!inWord) {      // a new word starts here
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

Tests: the sample sentence → `9`, `"  hi  there "` → `2`, `"   "` → `0`.

---

## Q5. Sum of the digits of an integer

**Question:** Compute the sum of the digits in an integer.

**Expected output:**
```
Input an integer: 25
The sum is 7
```

Your version worked for positive numbers. For a negative input, `%` gives negative digits (`-25` → `-7`), so `Math.abs` was added:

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

Tests: `Q_5(25)` → `7`, `Q_5(-25)` → `7`, `Q_5(0)` → `0`.

---

## Q6. Future investment value

**Question:** Compute the future investment value at a given interest rate for a specified number of years.

**Expected output:**
```
Input the investment amount: 1000
Input the rate of interest: 10
Input number of years: 5
Years   Future Value
1       1104.71
2       1220.39
3       1348.18
4       1489.35
5       1645.31
```

The expected numbers match **monthly compounding**:

`futureValue = amount × (1 + annualRate / 12)^(years × 12)`

(with the rate as a fraction, so 10 → 0.10).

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

Test: `Q_6(1000, 10, 5)` prints exactly the table above.

---

## Q7. Valid password

**Question:** Check whether a string is a valid password.

Rules:
- At least ten characters
- Only letters and digits
- At least two digits

**Expected output:**
```
Input a password: abcd1234
Password is valid: abcd1234
```

> ⚠️ The sheet's example is inconsistent with its own rules: `abcd1234` has only 8 characters, so by rule 1 it is **invalid**. The solution follows the written rules, so `abcd1234` returns `false`. Use something like `abcdefgh12` to see `true`.

Your logic was correct. This is a tidier version (the empty `;` branches and the misplaced comments are gone):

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
            return false;       // not a letter or digit
        }
    }
    return digits >= 2;
}
```

Tests: `"abcdefgh12"` → `true`, `"abcdefghi1"` → `false` (one digit), `"abcd123456!"` → `false` (symbol).

---

## Q8. Midpoint of three integers

**Question:** Accept three integers and return `true` if one of them is the middle point between the other two.

**Expected output:**
```
Input the first number: 2
Input the second number: 4
Input the third number: 6
Check whether the three said numbers has a midpoint! true
```

Your solution (average equals one of the numbers) is mathematically correct. If `avg == a`, then `2a = b + c`, so `a` is the midpoint. This integer-only version avoids `double` comparison:

```java
public static boolean Q_8(int a, int b, int c) {
    return 2 * a == b + c || 2 * b == a + c || 2 * c == a + b;
}
```

Tests: `(2,4,6)` → `true`, `(6,2,4)` → `true`, `(1,2,4)` → `false`.

---

## Full `main` (reading input with `Scanner`)

```java
import java.util.Scanner;

public class Sheet4 {
    // ... Q_1 to Q_8 from above ...

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter length in meters: ");
        double[] r = Q_1(input.nextDouble());
        System.out.printf("%.4f ft, %.4f in%n", r[0], r[1]);
        input.nextLine();                      // consume leftover newline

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
        String pw = input.nextLine();
        System.out.println(Q_7(pw) ? "Password is valid: " + pw : "Password is invalid");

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

**Scanner tip:** after `nextInt()` / `nextDouble()`, call `nextLine()` once before reading a full line with `nextLine()`. Otherwise the leftover newline makes the next `nextLine()` return an empty string.
