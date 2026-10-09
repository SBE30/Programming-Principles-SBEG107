# Sheet 1: Data Types and Operations — Solutions

**Course:** Basic Programming (SBE G107) | **Department:** SBME | **Cairo University**

---

## Index

- [Q0 — Print Hello and your name](#q0--print-hello-and-your-name)
- [Q1 — Evaluate expressions](#q1--evaluate-expressions)
- [Q2 — Volume of a cylinder](#q2--volume-of-a-cylinder)
- [Q3 — Minutes to hours and minutes](#q3--minutes-to-hours-and-minutes)
- [Q4 — Days to years, months, days](#q4--days-to-years-months-days)
- [Q5 — Number of garages](#q5--number-of-garages)
- [Q6 — Fahrenheit to Celsius](#q6--fahrenheit-to-celsius)
- [Q7 — Distance between two points](#q7--distance-between-two-points)
- [Q8 — Inches to meters](#q8--inches-to-meters)
- [Q9 — Minutes to years and days](#q9--minutes-to-years-and-days)
- [Q10 — Speed in m/s and km/h](#q10--speed-in-ms-and-kmh)
- [Q11 — Two integers: sum, difference, product, average, max, min](#q11--two-integers-sum-difference-product-average-max-min)

> All code below belongs to the same `main` method of `Sheet1.java`, which starts with:
> ```java
> import java.util.Scanner;
>
> public class Sheet1 {
>     public static void main(String[] args) {
>         Scanner input = new Scanner(System.in);
>         // ... answers below ...
>     }
> }
> ```

---

## Q0 — Print Hello and your name

**Question:** Write a Java program to print `'Hello'` on screen and your name on a separate line.

**Expected output:**
```
Hello
Adam Ahmed
```

**Answer:**
```java
System.out.println("Hello");
System.out.println("Adam Ahmed"); // replace with your name
```

---

## Q1 — Evaluate expressions

**Question:** Write a Java program to find the value of the specified expression.

| | | |
|---|---|---|
| a) `(101 + 0) / 3` | b) `3.0e-6 * 10000000.1` | c) `(false && false) \|\| (true && true)` |
| d) `(false \|\| false) && (true && true)` | e) `-5 + 8 * 6` | f) `(55+9) % 9` |
| g) `20 + -3*5 / 8` | h) `5 + 15 / 3 * 2 - 8 % 3` | |

**Answer:**
```java
// a)
System.out.print("Answer of a) ");
System.out.println((101 + 0) / 3);

// b)
System.out.print("Answer of b) ");
System.out.println(3.0e-6 * 10000000.1);

// c)
System.out.print("Answer of c) ");
System.out.println((false && false) || (true && true));

// d)
System.out.print("Answer of d) ");
System.out.println((false || false) && (true && true));

// e)
System.out.print("Answer of e) ");
System.out.println(-5 + 8 * 6);

// f)
System.out.print("Answer of f) ");
System.out.println((55 + 9) % 9);

// g)
System.out.print("Answer of g) ");
System.out.println(20 + -3 * 5 / 8);

// h)
System.out.print("Answer of h) ");
System.out.println(5 + 15 / 3 * 2 - 8 % 3);
```

**Output:**
```
Answer of a) 33
Answer of b) 30.0000003
Answer of c) true
Answer of d) false
Answer of e) 43
Answer of f) 1
Answer of g) 19
Answer of h) 13
```

**Explanation:**
- a) Both operands are `int`, so integer division gives `33` (not `33.67`).
- b) Double multiplication.
- c) `false || true` → `true`.
- d) `false && true` → `false`.
- e) `*` first: `-5 + 48 = 43`.
- f) `64 % 9 = 1`.
- g) `-3*5 = -15`, `-15 / 8 = -1` (integer division truncates toward zero), `20 + -1 = 19`.
- h) `15/3 = 5`, `5*2 = 10`, `8%3 = 2` → `5 + 10 - 2 = 13`.

---

## Q2 — Volume of a cylinder

**Question:** Calculate the volume of the cylinder. (Volume = π/4 · d² · h)

**Answer:**
```java
// let d = 5, h = 10
double d = 5;
double h = 10;
double volume = (Math.PI / 4) * d * d * h; // or use Math.pow(d, 2)
System.out.println("Volume of the cylinder of diamater =d and height =h is:  " + volume);
```

**Output (d = 5, h = 10):**
```
Volume of the cylinder of diamater =d and height =h is:  196.34954084936209
```

---

## Q3 — Minutes to hours and minutes

**Question:** Given number of minutes, calculate the number of hours and the remaining minutes.
For example, 385 minutes = 6 hours + 25 minutes.

**Answer:**
```java
int hour;
int m1 = 385;
int m2;
hour = m1 / 60;
m2 = m1 % 60;
System.out.println(m1 + " minutes= " + hour + " hours + " + m2 + " minute");
```

**Output:**
```
385 minutes= 6 hours + 25 minute
```

---

## Q4 — Days to years, months, days

**Question:** Calculate the equivalent of N days in years, months and days. (1 year = 365 days)
For example, 3724 days = 10 years + 2 months + 14 days.

**Answer:**
```java
int days1;
int years;
int months;
int remainDays;
int days2;
days1 = 3724;
years = days1 / 365;
remainDays = days1 % 365;
months = remainDays / 30;
days2 = remainDays % 30;

System.out.println(days1 + " days= " + years + " years + " + months + " months + " + days2 + " days");
```

**Output:**
```
3724 days= 10 years + 2 months + 14 days
```

---

## Q5 — Number of garages

**Question:** Calculate the number of garages needed for parking X cars if each garage capacity is Y cars.
For example, if X = 18 cars and Y = 7 cars, the number of garages needed is 3.

**Answer:**
```java
System.out.print("Enter the number of cars (X): ");
double X = input.nextDouble();
System.out.print("Enter the capacity of each garage (Y): ");
double Y = input.nextDouble();

/* Two ways:
   1- manual round up: (X + Y - 1) / Y   (with ints)
   2- using the ceil function (Math.ceil returns double, so we cast to int)
*/
int garages = (int) Math.ceil(X / Y);
System.out.println("Number of Garages needed = " + garages);
```

**Output (X = 18, Y = 7):**
```
Enter the number of cars (X): 18
Enter the capacity of each garage (Y): 7
Number of Garages needed = 3
```

---

## Q6 — Fahrenheit to Celsius

**Question:** Write a Java program to convert temperature from Fahrenheit to Celsius degrees.

**Expected output:**
```
Input a degree in Fahrenheit: 212

212.0 degree Fahrenheit is equal to 100.0 in Celsius
```

**Answer:**
```java
// C = (f - 32) * 5 / 9
double f, c;
System.out.println("Enter the Temp. in degree in Fahrenheit=  ");
f = input.nextDouble();
c = (f - 32) * 5 / 9;
System.out.println(f + " degree Fahrenheit is equal to " + c);
```

**Output (input 212):**
```
Enter the Temp. in degree in Fahrenheit=  
212.0 degree Fahrenheit is equal to 100.0
```

---

## Q7 — Distance between two points

**Question:** Calculate the distance between two points (X1, Y1) and (X2, Y2):

dist = √((X2 − X1)² + (Y2 − Y1)²)

**Answer:**
```java
// let x1 = 7, x2 = 9, y1 = 0, y2 = 4
double x1 = 7.00;
double x2 = 9.00;
double y1 = 0.0;
double y2 = 4.0;
double distance = Math.sqrt((Math.pow((x2 - x1), 2)) + Math.pow((y2 - y1), 2));
System.out.println("Distance between (x1,y1) , (x2 , y2) is = " + distance);
```

**Output:**
```
Distance between (x1,y1) , (x2 , y2) is = 4.47213595499958
```

---

## Q8 — Inches to meters

**Question:** Write a Java program that reads a number in inches and converts it to meters. (Hint: 1 inch = 0.0254 meter)

**Expected output:**
```
Input a value for inch: 1000
1000.0 inch is 25.4 meters
```

**Answer:**
```java
System.out.println("Input a value for inch:  ");
double lengthInInches = input.nextDouble();
double lengthInMeters = lengthInInches * 0.0254;
System.out.println(lengthInInches + " inch is " + lengthInMeters + " meters");
```

**Output (input 1000):**
```
Input a value for inch:  
1000.0 inch is 25.4 meters
```

---

## Q9 — Minutes to years and days

**Question:** Write a Java program to convert minutes into a number of years and days.

**Expected output:**
```
Input the number of minutes: 3456789
3456789 minutes is approximately 6 years and 210 days
```

**Answer:**
```java
System.out.println("Input the number of minutes:  ");
long minutesInput = input.nextLong();
long totalDays = minutesInput / 60 / 24;
long years = totalDays / 365;
long remainingDays = totalDays % 365;
System.out.println(minutesInput + " minutes is approximately " + years + " years and " + remainingDays + " days");
```

**Output (input 3456789):**
```
3456789 minutes is approximately 6 years and 210 days
```

---

## Q10 — Speed in m/s and km/h

**Question:** Write a Java program that asks the user for a distance (in meters) and the time taken (as three numbers: hours, minutes, seconds), and displays the speed in meters per second and kilometers per hour.

**Expected output:**
```
Input distance in meters: 2500
Input hour: 5
Input minutes: 56
Input seconds: 23
Your speed in meters/second is 0.11691531
Your speed in km/h is 0.42089513
```

**Answer:**
```java
System.out.println("Input distance in meters:  ");
double distanceTraveledInMeters = input.nextDouble();

System.out.println("Input hour:  ");
int traveledTimeHours = input.nextInt();

System.out.println("Input minutes:  ");
int traveledTimeMinutes = input.nextInt();

System.out.println("Input seconds:  ");
int traveledTimeSeconds = input.nextInt();

double totalTimeInSeconds = (traveledTimeHours * 3600) + (traveledTimeMinutes * 60) + (traveledTimeSeconds);
double speedInMeterPerSeconds = distanceTraveledInMeters / totalTimeInSeconds;
double speedInKiloMeterPerHour = speedInMeterPerSeconds * 18 / 5;
System.out.println("Your speed in meters/second is " + speedInMeterPerSeconds);
System.out.println("Your speed in km/h is  " + speedInKiloMeterPerHour);
```

**Output (2500 m, 5 h 56 m 23 s):**
```
Your speed in meters/second is 0.11691530655193377
Your speed in km/h is 0.4208951035869616
```

> The sheet shows fewer digits because it used `float`; the values are the same. Using `float` instead of `double` would give the exact digits from the sheet.

---

## Q11 — Two integers: sum, difference, product, average, max, min

**Question:** Write a Java program that accepts two integers from the user and then prints the sum, the difference, the product, the average, the maximum (the larger of the two integers), and the minimum (the smaller of the two integers).

**Expected output:**
```
Input 1st integer: 25
Input 2nd integer: 5
Sum of two integers: 30
Difference of two integers: 20
Product of two integers: 125
Average of two integers: 15.00
Max integer: 25
Min integer: 5
```

**Answer:**
```java
System.out.println("Input 1st integer:  ");
int firstInt = input.nextInt();

System.out.println("Input 2st integer:  ");
int secondInt = input.nextInt();

int sumOfFirstAndSecond = firstInt + secondInt;
int differenceOfFirstAndSecond = Math.abs(firstInt - secondInt);
int productOfFirstAndSecond = firstInt * secondInt;
double averageOfFirstAndSecond = (firstInt + secondInt) / 2.0;
int maxOfFirstAndSecond = (firstInt >= secondInt) ? firstInt : secondInt;
int minOfFirstAndSecond = (firstInt < secondInt) ? firstInt : secondInt;

System.out.println("Sum of two integers: " + sumOfFirstAndSecond);
System.out.println("Difference of two integers: " + differenceOfFirstAndSecond);
System.out.println("Product of two integers: " + productOfFirstAndSecond);
System.out.println("Average of two integers: " + averageOfFirstAndSecond);
System.out.println("Max integer: " + maxOfFirstAndSecond);
System.out.println("Min integer: " + minOfFirstAndSecond);
```

**Output (25 and 5):**
```
Sum of two integers: 30
Difference of two integers: 20
Product of two integers: 125
Average of two integers: 15.0
Max integer: 25
Min integer: 5
```
