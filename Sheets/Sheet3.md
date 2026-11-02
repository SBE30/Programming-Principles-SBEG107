# Sheet 3: Arrays & Loops

**Course:** CMP1242 – Basic Programming | **Department:** SBME | **Cairo University** | Spring 2023

## Index

1. [Question 1 – Average of an array](#question-1)
2. [Question 2 – Search for a value (k)](#question-2)
3. [Question 3 – Maximum and minimum](#question-3)
4. [Question 4 – Reverse an array](#question-4)
5. [Question 5 – Common elements of two arrays](#question-5)
6. [Question 6 – Equality of two arrays](#question-6)
7. [Question 7 – Count even and odd numbers](#question-7)
8. [Question 8 – Sum from 1 to N (positive odd)](#question-8)
9. [Question 9 – Sum of positive and negative elements](#question-9)
10. [Question 10 – Train trip time](#question-10)
11. [Question 11 – Medical devices price limit](#question-11)
12. [Question 12 – Students' grades](#question-12)
13. [Question 13 – Compare two 2D arrays](#question-13)
14. [Question 14 – First and last digits](#question-14)
15. [Question 15 – Count the digits](#question-15)
16. [Question 16 – Swap first and last digit](#question-16)
17. [Question 17 – Reverse a number](#question-17)
18. [Question 18 – Multiply the digits](#question-18)
19. [Question 19 – Pascal's triangle](#question-19)
20. [Question 20 – Star patterns](#question-20)

---

## Question 1
Write a Java program to calculate the average value of a given array.

```java
static void Q1() {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the numbers");
    int num1 = input.nextInt();
    int num2 = input.nextInt();
    int num3 = input.nextInt();
    int num4 = input.nextInt();
    int sum = 0;
    int[] arr = {num1, num2, num3, num4};
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }
    double average = (double) sum / arr.length;

    System.out.println("Average = " + average);
}
```

---

## Question 2
Write a Java program to test if an array contains a specific value (k).

```java
static void Q2() {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter K");
    int k = input.nextInt();

    int[] arr = {10, 20, 30, 40, 50};
    boolean found = false;
    for (int i = 0; i < arr.length; i++) {
        if (k == arr[i]) {
            found = true;
            break;
        }
    }
    if (found) {
        System.out.println("Value Found");
    } else {
        System.out.println("Value not Found");
    }
}
```

---

## Question 3
Write a Java program to find the maximum and minimum value of an array.

```java
static void Q3() {
    int arr[] = {36, 75, 83, 12, 3};
    int max = arr[0];
    int min = arr[0];
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] > max) {
            max = arr[i];
        }
        if (arr[i] < min) {
            min = arr[i];
        }
    }
    System.out.println("MAX is: " + max);
    System.out.println("MIN is: " + min);
}
```

---

## Question 4
Write a Java program to reverse an array of integer values.

```java
static void Q4() {
    int arr[] = {1, 2, 3, 4, 5};
    for (int i = 0; i < arr.length / 2; i++) {
        int temp = arr[i];
        arr[i] = arr[arr.length - 1 - i];
        arr[arr.length - 1 - i] = temp;
    }
    for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}
```

---

## Question 5
Write a Java program to find the common elements between two arrays of integers.

```java
static void Q5() {
    int A[] = {1, 2, 3, 4, 5};
    int B[] = {10, 4, 5, 20, 30};
    System.out.println("The common elements:");

    for (int i = 0; i < A.length; i++) {
        for (int j = 0; j < B.length; j++) {
            if (A[i] == B[j]) {
                System.out.println(A[i]);
                break;
            }
        }
    }
}
```

---

## Question 6
Write a Java program to test the equality of two arrays.

```java
static void Q6() {
    int A[] = {1, 2, 3, 4, 5};
    int B[] = {1, 2, 3, 4, 5};

    boolean equal = true;
    if (A.length != B.length) {
        equal = false;
    } else {
        for (int i = 0; i < A.length; i++) {
            if (A[i] != B[i]) {
                equal = false;
                break;
            }
        }
    }
    if (equal) {
        System.out.println("The arrays are equal");
    } else {
        System.out.println("The arrays are not equal");
    }
}
```

---

## Question 7
Write a Java program to find the number of even and odd integers in a given array of integers.

```java
static void Q7() {
    int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    int even = 0;
    int odd = 0;
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] % 2 == 0) {
            even++;
        } else {
            odd++;
        }
    }
    System.out.println("Even numbers: " + even);
    System.out.println("Odd numbers: " + odd);
}
```

---

## Question 8
Write a program to get a number N from the user, and check if it is positive and odd, it should print the summation of the numbers from 1 to N. Otherwise: it should display error message "Entered number is not an odd positive number" and exit the program.

Expected output:
```
Input a number: 7
Summation: 28
```
```
Input a number: 6
Error! Entered number is not an odd positive number
```

```java
static void Q8() {
    Scanner input = new Scanner(System.in);
    System.out.print("Input a number: ");
    int num = input.nextInt();
    int sum = 0;
    if (num > 0 && num % 2 != 0) {
        for (int i = 1; i <= num; i++) {
            sum += i;
        }
        System.out.println("Summation: " + sum);
    } else {
        System.out.println("Error! Entered number is not an odd positive number");
    }
}
```

---

## Question 9
Write a program to read an array of N numbers from the user and prints the sum of the positive and the sum of the negative elements.

```java
static void Q9() {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter N");
    int n = input.nextInt();

    int arr[] = new int[n];
    int positiveSum = 0;
    int negativeSum = 0;
    System.out.println("Enter Numbers:");

    for (int i = 0; i < n; i++) {
        arr[i] = input.nextInt();
        if (arr[i] > 0) {
            positiveSum += arr[i];
        } else if (arr[i] < 0) {
            negativeSum += arr[i];
        }
    }
    System.out.println("The sum of Positive Elements: " + positiveSum);
    System.out.println("The sum of Negative Elements: " + negativeSum);
}
```

---

## Question 10
Write a program that reads the departure time of a train and the arrival time, computes, and displays the trip time.

Example input:
```
Enter the departure time (hours) : 10
Enter the departure time (minutes) : 50
Enter the arrival time (hours) : 1
Enter the arrival time (minutes) : 20
```
Expected output:
```
The trip time (hours): 2
The trip time (minutes): 30
```

```java
static void Q10() {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the departure time (hours) : ");
    int dH = input.nextInt();

    System.out.print("Enter the departure time (minutes) : ");
    int dM = input.nextInt();

    System.out.print("Enter the arrival time (hours) : ");
    int aH = input.nextInt();

    System.out.print("Enter the arrival time (minutes) : ");
    int aM = input.nextInt();

    int departure = dH * 60 + dM;
    int arrival = aH * 60 + aM;
    int tripTime = arrival - departure;

    if (tripTime <= 0) {
        tripTime += 12 * 60;
    }
    int hours = tripTime / 60;
    int minutes = tripTime % 60;

    System.out.println("The trip time (hours): " + hours);
    System.out.println("The trip time (minutes): " + minutes);
}
```

---

## Question 11
Medical Equipment Company is planning to import a set of medical devices. However, they put a maximum limit on the price of the devices. Write a program that helps the company decide whether to buy the device or not. It should ask the user to enter the prices of devices to be imported and the price limit to buy the device. The program will then print the count of the devices with valid prices and the total payment of these devices, or an error message if all devices are excluded.

Example input:
```
Please enter the maximum price limit to buy a device: 500000
Please enter the prices of the devices: [55000, 650000, 220000, 900000, 120000, 88000, 345000, 740000]
```
Expected output:
```
The number of devices the company should buy is 5
The total payment = 828000
```

```java
static void Q11() {
    Scanner input = new Scanner(System.in);
    double totalCost = 0;
    int totalDevices = 0;

    System.out.print("Please enter the maximum price limit to buy a device: ");
    double limit = input.nextDouble();
    System.out.print("Please enter the number of devices: ");
    int number = input.nextInt();
    System.out.print("Please enter the prices of the devices: ");
    for (int i = 0; i < number; i++) {
        double cost = input.nextDouble();
        if (cost < limit) {
            totalCost += cost;
            totalDevices++;
        }
    }

    if (totalDevices == 0) {
        System.out.println("Error! All devices are excluded");
    } else {
        System.out.println("The number of devices the company should buy is " + totalDevices);
        System.out.println("The total payment = " + totalCost);
    }

    input.close();
}
```

---

## Question 12
Write a program to read an array of students' grades from the user. The valid grades are between 0 and 150. The program should do the following:

a) Produce a corresponding array (same size as the grades array) that has "V" or "I" in the same grade position; "V" if the grade is valid and "I" if it is invalid. For example, a grade array [90 -10 170 130 -2] will produce an output array [V I I V I].
b) Find and display the highest and lowest grades and specify their indexes.
c) Display the count of students with grades greater than 80%.
d) Allocate and display students with grades greater than average and their count.

```java
static void Q12() {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the number of students: ");
    int n = input.nextInt();
    int[] grades = new int[n];
    char[] validation = new char[n];

    System.out.print("Enter the grades of the students: ");
    for (int i = 0; i < n; i++) {
        grades[i] = input.nextInt();
    }

    // a) Validation array
    int validCount = 0;
    int sum = 0;
    for (int i = 0; i < n; i++) {
        if (grades[i] >= 0 && grades[i] <= 150) {
            validation[i] = 'V';
            validCount++;
            sum += grades[i];
        } else {
            validation[i] = 'I';
        }
    }
    System.out.print("Validation array: ");
    for (int i = 0; i < n; i++) {
        System.out.print(validation[i] + " ");
    }
    System.out.println();

    if (validCount == 0) {
        System.out.println("No valid grades were entered.");
        return;
    }

    // b) Highest and lowest valid grades with their indexes
    int max = -1, maxIndex = -1;
    int min = 151, minIndex = -1;
    for (int i = 0; i < n; i++) {
        if (validation[i] == 'V') {
            if (grades[i] > max) {
                max = grades[i];
                maxIndex = i;
            }
            if (grades[i] < min) {
                min = grades[i];
                minIndex = i;
            }
        }
    }
    System.out.println("Highest grade: " + max + " at index " + maxIndex);
    System.out.println("Lowest grade: " + min + " at index " + minIndex);

    // c) Count of students with grades greater than 80% (80% of 150 = 120)
    double threshold = 0.8 * 150;
    int above80 = 0;
    for (int i = 0; i < n; i++) {
        if (validation[i] == 'V' && grades[i] > threshold) {
            above80++;
        }
    }
    System.out.println("Students with grades > 80%: " + above80);

    // d) Students with grades greater than the average and their count
    double average = (double) sum / validCount;
    int aboveAvg = 0;
    System.out.println("Average = " + average);
    System.out.println("Students with grades greater than average:");
    for (int i = 0; i < n; i++) {
        if (validation[i] == 'V' && grades[i] > average) {
            System.out.println("Index " + i + " -> grade " + grades[i]);
            aboveAvg++;
        }
    }
    System.out.println("Count: " + aboveAvg);

    input.close();
}
```

---

## Question 13
Write a program to take two 2D arrays from the user and compare them, then store the results in a new 2D array (1 if the element in the 1st array is larger than the element in the 2nd array, 2 if the element in the 2nd array is larger than the element in the 1st array and 0 if they are equal). Check if the array dimensions match first.

```java
static void Q13() {
    Scanner input = new Scanner(System.in);

    // First array
    System.out.print("Enter rows and columns of the 1st array: ");
    int r1 = input.nextInt();
    int c1 = input.nextInt();
    int[][] A = new int[r1][c1];
    System.out.println("Enter elements of the 1st array:");
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
            A[i][j] = input.nextInt();
        }
    }

    // Second array
    System.out.print("Enter rows and columns of the 2nd array: ");
    int r2 = input.nextInt();
    int c2 = input.nextInt();
    int[][] B = new int[r2][c2];
    System.out.println("Enter elements of the 2nd array:");
    for (int i = 0; i < r2; i++) {
        for (int j = 0; j < c2; j++) {
            B[i][j] = input.nextInt();
        }
    }

    // Check dimensions first
    if (r1 != r2 || c1 != c2) {
        System.out.println("Error! The dimensions of the arrays do not match.");
        return;
    }

    // Compare and store the results
    int[][] result = new int[r1][c1];
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
            if (A[i][j] > B[i][j]) {
                result[i][j] = 1;
            } else if (A[i][j] < B[i][j]) {
                result[i][j] = 2;
            } else {
                result[i][j] = 0;
            }
        }
    }

    System.out.println("Result array:");
    for (int i = 0; i < r1; i++) {
        for (int j = 0; j < c1; j++) {
            System.out.print(result[i][j] + " ");
        }
        System.out.println();
    }

    input.close();
}
```

---

## Question 14
Write a Java program to input a number from the user and find the first and last digits of a number.

```java
static void Q14() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    int number = input.nextInt();

    String digits = String.valueOf(Math.abs(number));

    System.out.println("First digit: " + digits.charAt(0));
    System.out.println("Last digit: " + digits.charAt(digits.length() - 1));

    input.close();
}
```

---

## Question 15
Write a program to input a number from the user and count a number of the digits in that given integer.

```java
static void Q15() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    int number = input.nextInt();
    int count = 0;
    do {
        number /= 10;
        count++;
    } while (number != 0);

    System.out.println("Number of digits in your number: " + count);

    input.close();
}
```

---

## Question 16
Write a program to input a number from the user and swap the first and the last digit of the given number.

```java
static void Q16() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    int number = input.nextInt();
    int number1 = number;
    int count = 0;
    do {
        number /= 10;
        count++;
    } while (number != 0);

    int lastDigit = number1 % 10;
    int power = (int) Math.pow(10, count - 1);
    int firstDigit = number1 / power;
    number1 = number1 - lastDigit - firstDigit * power
            + firstDigit + lastDigit * power;

    System.out.println("Your new number after swapping is " + number1);

    input.close();
}
```

---

## Question 17
Write a program to input a number from the user and find the reverse of the given number.

```java
static void Q17() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    int number = input.nextInt();
    int number1 = number;
    int count = 0;
    do {
        number /= 10;
        count++;
    } while (number != 0);

    int newNumber = 0;

    for (int i = 0; i < count; i++) {
        int digit = number1 / (int) Math.pow(10, count - i - 1);
        newNumber = newNumber + (digit % 10) * (int) Math.pow(10, i);
    }

    System.out.println("Your number after reversing is " + newNumber);

    input.close();
}
```

---

## Question 18
Write a program to input a number from the user as a string then print the multiplication of the digits of that given number.

```java
static void Q18() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    String number = input.nextLine();

    int result = number.charAt(0) - '0';

    for (int i = 1; i < number.length(); i++) {
        result *= number.charAt(i) - '0';
    }

    System.out.println("The multiplication of the digits is " + result);

    input.close();
}
```

---

## Question 19
Write a program to take an integer "n" from the user, then print Pascal's triangle to the nth row.

```java
static void Q19() {
    Scanner input = new Scanner(System.in);
    System.out.print("Please enter a number: ");
    int n = input.nextInt();

    int[][] pascal = new int[n][n];
    pascal[0][0] = 1;
    for (int i = 1; i < n; i++) {
        for (int j = 0; j <= i; j++) {
            if (j == 0) {
                pascal[i][j] = pascal[i - 1][j];
            } else if (j == i) {
                pascal[i][j] = pascal[i - 1][j - 1];
            } else {
                pascal[i][j] = pascal[i - 1][j] + pascal[i - 1][j - 1];
            }
        }
    }

    for (int i = 0; i < n; i++) {
        for (int j = 0; j <= i; j++) {
            System.out.print(pascal[i][j] + " ");
        }
        System.out.println();
    }

    input.close();
}
```

---

## Question 20
Write a Java program to print the following pattern.

```
* * * * *
* * * *
* * *
* *
*
```
```
*
* *
* * *
* * * *
* * * * *
```

```java
static void Q20() {
    int rows = 5;

    // Pattern 1: decreasing
    for (int i = rows; i >= 1; i--) {
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }

    System.out.println();

    // Pattern 2: increasing
    for (int i = 1; i <= rows; i++) {
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }
}
```
