# Java Loop & Array Programming – Questions, Answers & Expected Output

## Index


**[BASIC LEVEL (1–20)](#basic-level-120)**

- [Q1. Print numbers from 1 to 10 using for loop.](#q1-print-numbers-from-1-to-10-using-for-loop)
- [Q2. Print numbers from 10 to 1 using while loop.](#q2-print-numbers-from-10-to-1-using-while-loop)
- [Q3. Print even numbers between 1 to 50.](#q3-print-even-numbers-between-1-to-50)
- [Q4. Print odd numbers between 1 to 50.](#q4-print-odd-numbers-between-1-to-50)
- [Q5. Find sum of first 10 natural numbers.](#q5-find-sum-of-first-10-natural-numbers)
- [Q6. Print multiplication table of a given number.](#q6-print-multiplication-table-of-a-given-number)
- [Q7. Count digits of a given number using loop.](#q7-count-digits-of-a-given-number-using-loop)
- [Q8. Reverse a number using loop.](#q8-reverse-a-number-using-loop)
- [Q9. Check whether a number is palindrome or not.](#q9-check-whether-a-number-is-palindrome-or-not)
- [Q10. Find factorial of a number using for loop.](#q10-find-factorial-of-a-number-using-for-loop)
- [Q11. Declare and print elements of a 1D array.](#q11-declare-and-print-elements-of-a-1d-array)
- [Q12. Find sum of all elements of an array.](#q12-find-sum-of-all-elements-of-an-array)
- [Q13. Find average of array elements.](#q13-find-average-of-array-elements)
- [Q14. Find maximum element in an array.](#q14-find-maximum-element-in-an-array)
- [Q15. Find minimum element in an array.](#q15-find-minimum-element-in-an-array)
- [Q16. Count total elements in an array.](#q16-count-total-elements-in-an-array)
- [Q17. Print array elements using for-each loop.](#q17-print-array-elements-using-for-each-loop)
- [Q18. Search an element in array using linear search.](#q18-search-an-element-in-array-using-linear-search)
- [Q19. Copy one array into another array.](#q19-copy-one-array-into-another-array)
- [Q20. Print array elements in reverse order.](#q20-print-array-elements-in-reverse-order)

**[INTERMEDIATE LEVEL (21–35)](#intermediate-level-2135)**

- [Q21. Print Fibonacci series up to N terms.](#q21-print-fibonacci-series-up-to-n-terms)
- [Q22. Check whether a number is prime or not.](#q22-check-whether-a-number-is-prime-or-not)
- [Q23. Print all prime numbers between 1 to 100.](#q23-print-all-prime-numbers-between-1-to-100)
- [Q24. Find sum of digits of a number.](#q24-find-sum-of-digits-of-a-number)
- [Q25. Check Armstrong number.](#q25-check-armstrong-number)
- [Q26. Find GCD of two numbers using loop.](#q26-find-gcd-of-two-numbers-using-loop)
- [Q27. Sort array elements in ascending order.](#q27-sort-array-elements-in-ascending-order)
- [Q28. Sort array elements in descending order.](#q28-sort-array-elements-in-descending-order)
- [Q29. Find second largest element in an array.](#q29-find-second-largest-element-in-an-array)
- [Q30. Find second smallest element in an array.](#q30-find-second-smallest-element-in-an-array)
- [Q31. Count even and odd numbers in array.](#q31-count-even-and-odd-numbers-in-array)
- [Q32. Remove duplicate elements from array.](#q32-remove-duplicate-elements-from-array)
- [Q33. Merge two arrays into a single array.](#q33-merge-two-arrays-into-a-single-array)
- [Q34. Find frequency of each element in array.](#q34-find-frequency-of-each-element-in-array)
- [Q35. Rotate array elements left by one position.](#q35-rotate-array-elements-left-by-one-position)

**[ADVANCED LEVEL (36–40)](#advanced-level-3640)**

- [Q36. Rotate array elements right by one position.](#q36-rotate-array-elements-right-by-one-position)
- [Q37. Find common elements between two arrays.](#q37-find-common-elements-between-two-arrays)
- [Q38. Check whether array is sorted or not.](#q38-check-whether-array-is-sorted-or-not)
- [Q39. Split array into two halves.](#q39-split-array-into-two-halves)

---

> Required imports for the programs that use them:
> ```java
> import java.util.Scanner;
> import java.util.Arrays;
> ```
> Every solution is a `static` method. Call it from `main`, e.g. `Q1();`.

---

## BASIC LEVEL (1–20)

### Q1. Print numbers from 1 to 10 using for loop.

```java
static void Q1() {
    for (int i = 1; i <= 10; i++) {
        System.out.println(i);
    }
}
```

**Expected output:**
```
1
2
3
4
5
6
7
8
9
10
```

---

### Q2. Print numbers from 10 to 1 using while loop.

```java
static void Q2() {
    int i = 10;
    while (i >= 1) {
        System.out.println(i);
        i--;
    }
}
```

**Expected output:**
```
10
9
8
7
6
5
4
3
2
1
```

---

### Q3. Print even numbers between 1 to 50.

```java
static void Q3() {
    for (int i = 2; i <= 50; i += 2) {
        System.out.println(i);
    }
}
```

**Expected output (one number per line):**
```
2
4
6
8
10
12
14
16
18
20
22
24
26
28
30
32
34
36
38
40
42
44
46
48
50
```

---

### Q4. Print odd numbers between 1 to 50.

```java
static void Q4() {
    for (int i = 1; i <= 50; i += 2) {
        System.out.println(i);
    }
}
```

**Expected output (one number per line):**
```
1
3
5
7
9
11
13
15
17
19
21
23
25
27
29
31
33
35
37
39
41
43
45
47
49
```

---

### Q5. Find sum of first 10 natural numbers.

```java
static void Q5() {
    int sum = 0;

    for (int i = 1; i <= 10; i++) {
        sum = sum + i;
    }

    System.out.println("Sum = " + sum);
}
```

**Expected output:**
```
Sum = 55
```

---

### Q6. Print multiplication table of a given number.

```java
static void Q6() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int number = input.nextInt();

    for (int i = 1; i <= 10; i++) {
        System.out.println(number + " x " + i + " = " + (number * i));
    }

    input.close();
}
```

**Expected output (input = 5):**
```
Enter a number: 5
5 x 1 = 5
5 x 2 = 10
5 x 3 = 15
5 x 4 = 20
5 x 5 = 25
5 x 6 = 30
5 x 7 = 35
5 x 8 = 40
5 x 9 = 45
5 x 10 = 50
```

---

### Q7. Count digits of a given number using loop.

```java
static void Q7() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int number = input.nextInt();

    number = Math.abs(number);
    int count = 0;

    if (number == 0) {
        count = 1;
    } else {
        while (number > 0) {
            number = number / 10;
            count++;
        }
    }

    System.out.println("Number of digits = " + count);

    input.close();
}
```

**Expected output (input = 12345):**
```
Enter a number: 12345
Number of digits = 5
```

---

### Q8. Reverse a number using loop.

```java
static void Q8() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number to be reversed");
    int num = sc.nextInt();                      // get a number from the keyboard

    String strNum = Integer.toString(num);       // convert number to string

    String strFinal = "";
    for (int i = strNum.length() - 1; i >= 0; i--) {   // loop backwards
        strFinal += strNum.charAt(i);            // add the character at index i
    }

    System.out.println(strFinal);
}
```

**Expected output (input = 12345):**
```
Enter a number to be reversed
54321
```

---

### Q9. Check whether a number is palindrome or not.

```java
static void Q9() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number to check if it is a palindrome (eg. 1465641)");
    int num = sc.nextInt();

    String strNum = Integer.toString(num);

    String strReversed = "";    // reverse the number and compare with the original
    for (int i = strNum.length() - 1; i >= 0; i--) {
        strReversed += strNum.charAt(i);
    }

    if (strNum.equals(strReversed)) {
        System.out.println("It is a palindrome");
    } else {
        System.out.println("It is NOT a palindrome");
    }
}
```

**Expected output (input = 1465641):**
```
Enter a number to check if it is a palindrome (eg. 1465641)
It is a palindrome
```

**Expected output (input = 123):**
```
Enter a number to check if it is a palindrome (eg. 1465641)
It is NOT a palindrome
```

---

### Q10. Find factorial of a number using for loop.

```java
static void Q10() {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number to calculate its factorial");
    int num = sc.nextInt();

    int finalResult = 1;

    // Start at i = 2 because multiplying by 1 has no effect.
    // For 0 and 1 the loop doesn't run, so the result stays 1.
    for (int i = 2; i <= num; i++) {
        finalResult *= i;
    }

    System.out.println(finalResult);
}
```

**Expected output (input = 5):**
```
Enter a number to calculate its factorial
120
```

> Note: `int` overflows above 12!. Use `long` for bigger numbers.

---

### Q11. Declare and print elements of a 1D array.

```java
static void Q11() {
    int arr[] = {1, 2, 3, 4, 5, 6};
    System.out.println("Printing the array's elements:");
    for (int element : arr) {
        System.out.println(element);
    }
}
```

**Expected output:**
```
Printing the array's elements:
1
2
3
4
5
6
```

---

### Q12. Find sum of all elements of an array.

```java
static void Q12() {
    int arr[] = {1, 2, 3, 4, 5, 6};
    int finalResult = 0;

    System.out.println("Sum of the array's elements:");
    for (int element : arr) {
        finalResult += element;
    }

    System.out.println(finalResult);
}
```

**Expected output:**
```
Sum of the array's elements:
21
```

---

### Q13. Find average of array elements.

```java
static void Q13() {
    int arr[] = {1, 2, 3, 4, 5, 6};
    int sum = 0;

    for (int element : arr) {
        sum += element;
    }

    double average = (double) sum / arr.length;   // cast to double to keep the decimal part

    System.out.println("Average of the array's elements:");
    System.out.println(average);
}
```

**Expected output:**
```
Average of the array's elements:
3.5
```

---

### Q14. Find maximum element in an array.

```java
static void Q14() {
    int arr[] = {1, 2, 3, 4, 5, 6};

    // Assume the first element is the max; replace it if we find a bigger one
    int max = arr[0];
    for (int element : arr) {
        if (element > max) {
            max = element;
        }
    }

    System.out.println("Max element in the array:");
    System.out.println(max);
}
```

**Expected output:**
```
Max element in the array:
6
```

---

### Q15. Find minimum element in an array.

```java
static void Q15() {
    int arr[] = {1, 2, 3, 4, 5, 6};

    int min = arr[0];
    for (int element : arr) {
        if (element < min) {
            min = element;
        }
    }

    System.out.println("Min element in the array:");
    System.out.println(min);
}
```

**Expected output:**
```
Min element in the array:
1
```

---

### Q16. Count total elements in an array.

```java
static void Q16() {
    int[] arr = {1, 2, 3, 4, 5, 6};

    int totalElements = arr.length;
    System.out.println("Total elements in the array: " + totalElements);
}
```

**Expected output:**
```
Total elements in the array: 6
```

---

### Q17. Print array elements using for-each loop.

```java
static void Q17() {
    int[] numbers = {1, 2, 3, 4, 5};

    for (int num : numbers) {
        System.out.println(num);
    }
}
```

**Expected output:**
```
1
2
3
4
5
```

---

### Q18. Search an element in array using linear search.

```java
static void Q18() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter your number : ");
    int num = input.nextInt();

    int[] arr = {1, 2, 3, 4, 5, 6};
    boolean found = false;

    for (int element : arr) {
        if (element == num) {
            found = true;
            break;
        }
    }

    if (found) {
        System.out.println("The number " + num + " is present in the array.");
    } else {
        System.out.println("The number " + num + " is not present in the array.");
    }
}
```

**Expected output (input = 4):**
```
Please enter your number : 4
The number 4 is present in the array.
```

**Expected output (input = 10):**
```
Please enter your number : 10
The number 10 is not present in the array.
```

---

### Q19. Copy one array into another array.

```java
static void Q19() {
    int[] arr1 = {1, 2, 3, 4, 5, 6};
    int[] arr2 = new int[arr1.length];

    for (int i = 0; i < arr1.length; i++) {
        arr2[i] = arr1[i];
    }

    System.out.println("Copied array:");
    for (int element : arr2) {
        System.out.print(element + " ");
    }
}
```

**Expected output:**
```
Copied array:
1 2 3 4 5 6 
```

---

### Q20. Print array elements in reverse order.

```java
static void Q20() {
    int[] arr = {1, 2, 3, 4, 5, 6};

    for (int i = arr.length - 1; i >= 0; i--) {
        System.out.print(arr[i] + " ");
    }
}
```

**Expected output:**
```
6 5 4 3 2 1 
```

---

## INTERMEDIATE LEVEL (21–35)

### Q21. Print Fibonacci series up to N terms.

```java
static void Q21() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the number of terms for Fibonacci series: ");
    int n = scanner.nextInt();

    int firstTerm = 0;
    int secondTerm = 1;

    System.out.print("Fibonacci Series (" + n + " terms): ");

    for (int i = 1; i <= n; i++) {
        System.out.print(firstTerm + " ");

        // Calculate the next term
        int nextTerm = firstTerm + secondTerm;
        firstTerm = secondTerm;
        secondTerm = nextTerm;
    }
}
```

**Expected output (input = 10):**
```
Enter the number of terms for Fibonacci series: 10
Fibonacci Series (10 terms): 0 1 1 2 3 5 8 13 21 34 
```

---

### Q22. Check whether a number is prime or not.

```java
public static boolean Q22(int n) {
    if (n < 2) {            // 0, 1 and negatives are not prime
        return false;
    }
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) {
            return false;
        }
    }
    return true;
}
```

**Example usage:**
```java
System.out.println(Q22(29));
System.out.println(Q22(15));
```

**Expected output:**
```
true
false
```

---

### Q23. Print all prime numbers between 1 to 100.

```java
public static void Q23(int n1, int n2) {
    for (int i = n1; i <= n2; i++) {
        if (Q22(i)) {                 // reuse the prime check from Q22
            System.out.print(i + " ");
        }
    }
}
```

**Example usage:** `Q23(1, 100);`

**Expected output:**
```
2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 53 59 61 67 71 73 79 83 89 97 
```

---

### Q24. Find sum of digits of a number.

```java
public static int Q24(int n) {
    int sum = 0;
    int temp = n;
    for (int k = 1; n / k > 0; k *= 10) {
        sum += temp % 10;   // get the last digit of the current value of temp
        temp /= 10;         // remove it
    }
    return sum;
}
```

**Example usage:** `System.out.println(Q24(1234));`

**Expected output:**
```
10
```

---

### Q25. Check Armstrong number.

```java
public static boolean Q25(int n) {
    // temp variable so we do not mess with the condition n == sumOfDigitsToPower
    int temp = n;

    // get number of digits
    int digits = 0;
    for (int i = 1; n / i > 0; i *= 10) {
        digits++;
    }

    // check
    int sumOfDigitsToPower = 0;
    for (int j = 0; j < digits; j++) {
        sumOfDigitsToPower += Math.pow(temp % 10, digits);   // temp % 10 is the last digit
        temp /= 10;                                          // remove it
    }
    return sumOfDigitsToPower == n;
}
```

**Example usage:**
```java
System.out.println(Q25(153));   // 1^3 + 5^3 + 3^3 = 153
System.out.println(Q25(123));
```

**Expected output:**
```
true
false
```

---

### Q26. Find GCD of two numbers using loop.

```java
public static int Q26(int n, int m) {
    int gcd = 1;
    for (int divisor = 2; divisor <= n && divisor <= m; divisor++) {
        if (n % divisor == 0 && m % divisor == 0) {
            gcd = divisor;
        }
    }
    return gcd;
}
```

**Example usage:** `System.out.println(Q26(48, 18));`

**Expected output:**
```
6
```

---

### Q27. Sort array elements in ascending order.

Selection sort:

```java
public static void Q27(int[] list) {
    for (int i = 0; i < list.length - 1; i++) {
        // Find the minimum in the list[i..list.length-1]
        int currentMin = list[i];
        int currentMinIndex = i;

        for (int j = i + 1; j < list.length; j++) {
            if (currentMin > list[j]) {
                currentMin = list[j];
                currentMinIndex = j;
            }
        }

        // Swap list[i] with list[currentMinIndex] if necessary
        if (currentMinIndex != i) {
            list[currentMinIndex] = list[i];
            list[i] = currentMin;
        }
    }
}
```

**Example usage:**
```java
int[] a = {5, 2, 9, 1, 7};
Q27(a);
System.out.println(Arrays.toString(a));
```

**Expected output:**
```
[1, 2, 5, 7, 9]
```

---

### Q28. Sort array elements in descending order.

Bubble sort (the comparison is `<` so the biggest values move to the front):

```java
static void Q28() {
    int[] arr = {4, 5, 6, 8, 9, 3, 8, 2};
    int n = arr.length;

    for (int i = 0; i < n - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr[j] < arr[j + 1]) {          // swap if the left one is smaller
                int tmp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = tmp;
                swapped = true;
            }
        }
        if (!swapped) {
            break;   // already sorted
        }
    }

    System.out.println(Arrays.toString(arr));
}
```

**Expected output:**
```
[9, 8, 8, 6, 5, 4, 3, 2]
```

---

### Q29. Find second largest element in an array.

```java
static void Q29() {
    int[] arr = {-4, 1, 0, -8, 1};
    int n = arr.length;

    int max = arr[0];
    int secMax = Integer.MIN_VALUE;   // works for negative numbers too

    for (int i = 1; i < n; i++) {
        int x = arr[i];

        if (x > max) {
            secMax = max;
            max = x;
        } else if (x != max && x > secMax) {
            secMax = x;
        }
    }

    System.out.println("Max: " + max);
    System.out.println("sec Max: " + secMax);
}
```

**Expected output:**
```
Max: 1
sec Max: 0
```

---

### Q30. Find second smallest element in an array.

```java
static void Q30() {
    int[] arr = {4, 0, 9, 0, 8, 1};
    int n = arr.length;

    int min = arr[0];
    int secMin = Integer.MAX_VALUE;   // works for any numbers

    for (int i = 1; i < n; i++) {
        int x = arr[i];

        if (x < min) {
            secMin = min;
            min = x;
        } else if (x != min && x < secMin) {
            secMin = x;
        }
    }

    System.out.println("Min: " + min);
    System.out.println("sec Min : " + secMin);
}
```

**Expected output:**
```
Min: 0
sec Min : 1
```

---

### Q31. Count even and odd numbers in array.

```java
static void Q31() {
    int[] arr = {4, 3, 9, 90, 55, 12, 8, 1};

    int evenCounter = 0;
    int oddCounter = 0;

    for (var num : arr) {
        if (num % 2 == 0) {
            evenCounter++;
        } else {
            oddCounter++;
        }
    }

    System.out.println("even counter: " + evenCounter);
    System.out.println("odd counter: " + oddCounter);
}
```

**Expected output:**
```
even counter: 4
odd counter: 4
```

---

### Q32. Remove duplicate elements from array.

```java
static void Q32() {
    int[] arr = {4, 3, 9, 4, 55, 3, 8, 8};
    int n = arr.length;
    int[] temp = new int[n];
    int count = 0;                        // number of unique elements found

    for (int i = 0; i < n; i++) {
        boolean isDuplicate = false;

        for (int j = 0; j < count; j++) {
            if (arr[i] == temp[j]) {
                isDuplicate = true;
                break;
            }
        }

        if (!isDuplicate) {
            temp[count] = arr[i];
            count++;
        }
    }

    // copy into an array of exact size
    int[] result = new int[count];
    for (int i = 0; i < count; i++) {
        result[i] = temp[i];
    }

    for (int i = 0; i < result.length; i++) {
        System.out.print(result[i] + " ");
    }
}
```

**Expected output:**
```
4 3 9 55 8 
```

---

### Q33. Merge two arrays into a single array.

```java
static void Q33() {
    int[] arr = {4, 3, 9, 4, 55, 3, 8, 8};
    int arr1Length = arr.length;

    int[] arr2 = {3, 1, 66, 74, 223, 6};
    int arr2Length = arr2.length;

    int totalLength = arr1Length + arr2Length;
    int[] merge = new int[totalLength];

    // add arr
    for (int i = 0; i < arr1Length; i++) {
        merge[i] = arr[i];
    }
    // add arr2
    for (int i = arr1Length; i < totalLength; i++) {
        merge[i] = arr2[i - arr1Length];
    }

    // print merged array
    for (int i = 0; i < merge.length; i++) {
        System.out.print(merge[i] + " ");
    }
}
```

**Expected output:**
```
4 3 9 4 55 3 8 8 3 1 66 74 223 6 
```

---

### Q34. Find frequency of each element in array.

```java
static void Q34() {
    int[] arr = {4, 4, 3, 4, 2, 3, 2, 3};
    int length = arr.length;

    boolean[] visited = new boolean[length];

    for (int i = 0; i < length; i++) {
        int counter = 0;
        if (visited[i]) {
            continue;
        }

        for (int j = 0; j < length; j++) {
            if (arr[i] == arr[j]) {
                visited[j] = true;
                counter++;
            }
        }

        System.out.println(arr[i] + " repeated " + counter + " times");
    }
}
```

**Expected output:**
```
4 repeated 3 times
3 repeated 3 times
2 repeated 2 times
```

---

### Q35. Rotate array elements left by one position.

```java
static void Q35() {
    int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    int first = arr[0];                       // save the first element

    for (int i = 0; i < arr.length - 1; i++) {
        arr[i] = arr[i + 1];                  // shift everything one step left
    }

    arr[arr.length - 1] = first;              // put the first element at the end
    System.out.println(Arrays.toString(arr));
}
```

**Expected output:**
```
[1, 2, 3, 4, 5, 6, 7, 8, 9, 0]
```

---

## ADVANCED LEVEL (36–40)

### Q36. Rotate array elements right by one position.

```java
static void Q36() {
    int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    int last = arr[arr.length - 1];           // save the last element

    for (int i = arr.length - 1; i > 0; i--) {
        arr[i] = arr[i - 1];                  // shift everything one step right
    }

    arr[0] = last;                            // put the last element at the start
    System.out.println(Arrays.toString(arr));
}
```

**Expected output:**
```
[9, 0, 1, 2, 3, 4, 5, 6, 7, 8]
```

---

### Q37. Find common elements between two arrays.

```java
static void Q37() {
    int[] arr1 = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] arr2 = {10, 11, 2, 3, 4, 15, 16, 17, 18, 19};

    // compare every element of arr1 with every element of arr2
    for (int i = 0; i < arr1.length; i++) {
        for (int j = 0; j < arr2.length; j++) {
            if (arr1[i] == arr2[j]) {
                System.out.print(arr1[i] + " ");
                break;
            }
        }
    }
    System.out.print("\n");
}
```

**Expected output:**
```
2 3 4 
```

---

### Q38. Check whether array is sorted or not.

```java
static void Q38() {
    int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

    for (int i = 0; i < arr.length - 1; i++) {
        if (arr[i] > arr[i + 1]) {
            System.out.println("Array is not sorted");
            return;
        }
    }
    System.out.println("Array is sorted");
}
```

**Expected output:**
```
Array is sorted
```

**Expected output (if arr = {3, 1, 2}):**
```
Array is not sorted
```

---

### Q39. Split array into two halves.

```java
static void Q39() {
    int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

    int mid = arr.length / 2;
    int[] split1 = new int[mid];
    int[] split2 = new int[arr.length - mid];   // works for odd lengths too

    for (int i = 0; i < mid; i++) {
        split1[i] = arr[i];
    }
    for (int i = mid; i < arr.length; i++) {
        split2[i - mid] = arr[i];
    }

    System.out.println(Arrays.toString(split1));
    System.out.println(Arrays.toString(split2));
}
```

**Expected output:**
```
[0, 1, 2, 3, 4]
[5, 6, 7, 8, 9]
```

---

> The question file says 40 questions but only lists 39 (the Advanced level ends at #39), so there is no Q40 here.
