# Java Methods – Questions and Solutions

## Contents
1. [Pentagonal Numbers](#1-pentagonal-numbers)
2. [Reversing an Integer](#2-reversing-an-integer)
3. [Sum Series](#3-sum-series)
4. [Estimate π](#4-estimate-π)
5. [Display a Matrix of 0s and 1s](#5-display-a-matrix-of-0s-and-1s)
6. [Triangles](#6-triangles)
7. [Approximate the Square Root (Babylonian Method)](#7-approximate-the-square-root-babylonian-method)
8. [Game: Eight Queens](#8-game-eight-queens)

---

# 1. Pentagonal Numbers

## Question
A pentagonal number is defined as `n(3n-1)/2` for `n = 1, 2, ...`, so the first few are 1, 5, 12, 22, ...
Write a method that checks if `m` is a pentagonal number.

## Idea
Start from `m = n(3n-1)/2`, which rearranges to `3n² - n - 2m = 0`.
The quadratic formula (keeping the positive root) gives:

```
n = (1 + sqrt(1 + 24m)) / 6
```

`m` is pentagonal if `n` is a positive integer.

> Floating-point caution: comparing `n - (int)n == 0` can fail because of rounding.
> A safer approach is to round `n` to the nearest integer and **verify** it by plugging it back into the formula.

## Solution
```java
public static boolean isPentagonalNumber(int m)
{
  if (m < 1)
    return false;

  double root = (1 + Math.sqrt(1 + 24.0 * m)) / 6;
  long n = Math.round(root);               // nearest integer candidate

  return n >= 1 && n * (3 * n - 1) / 2 == m;   // verify exactly with integer math
}
```

## Example
| m  | Result |
|----|--------|
| 1  | true   |
| 12 | true   |
| 13 | false  |

---

# 2. Reversing an Integer

## Question
Write a method to reverse the digits of an integer.

## Idea
Notice that `234 = 2*10² + 3*10¹ + 4*10⁰` and `432 = 4*10² + 3*10¹ + 2*10⁰`.
So one approach is: count the digits, then multiply each digit by the matching power of 10.

A simpler approach that needs no digit count: repeatedly take the last digit (`n % 10`),
append it to the result (`reversed * 10 + digit`), and drop it from `n` (`n /= 10`).

## Solution 1 – Place values (digit count + powers of 10)
```java
public static int reverse(int n)
{
  int reversed = 0, digitNum = 1;

  // determine the number of digits
  for (int original = n; original / 10 > 0; original /= 10, digitNum++);

  // the last digit gets the highest power of 10
  for (int i = digitNum; i > 0; i--, n /= 10)
  {
    reversed += (n % 10) * (int) Math.pow(10, i - 1);
  }
  return reversed;
}
```

## Solution 2 – Shift digits (preferred)
```java
public static int reverse(int n)
{
  int reversed = 0;
  while (n != 0)
  {
    reversed = reversed * 10 + n % 10;   // append last digit
    n /= 10;                             // remove last digit
  }
  return reversed;
}
```

## Example
`reverse(234)` → `432`

---

# 3. Sum Series

## Question
Write a method to compute the summation:

```
Σ = 1/2 + 2/3 + 3/4 + ... up to x terms
```

## Idea
The n-th term has the form `n / (n + 1)`.
Beware of **integer division**: cast to `double` before dividing.

## Solution
```java
public static double summation(int x)
{
  double sum = 0;
  for (int i = 1; i <= x; i++)
  {
    sum += (double) i / (i + 1);
  }
  return sum;
}
```

## Example
`summation(3)` = 1/2 + 2/3 + 3/4 ≈ `1.9167`

---

# 4. Estimate π

## Question
π can be computed using:

```
π ≈ 4(1 - 1/3 + 1/5 - 1/7 + 1/9 - 1/11 + ...)
```

Write a method to estimate π using this series up to `x` terms.

## Idea
The n-th term is `(-1)^(n+1) / (2n - 1)`.
The sign alternates (+, −, +, ...), the denominator takes odd numbers (1, 3, 5, ...).
Multiply the final sum by 4.

## Solution
```java
public static double pi(int x)
{
  double sum = 0;
  for (int i = 1; i <= x; i++)
  {
    sum += Math.pow(-1, i + 1) / (2 * i - 1);
  }
  return 4 * sum;
}
```

## Example
| x       | Estimate     |
|---------|--------------|
| 10      | ≈ 3.0418     |
| 10000   | ≈ 3.14149    |

More terms → better accuracy (the series converges slowly).

---

# 5. Display a Matrix of 0s and 1s

## Question
Write a method that displays an `n`-by-`n` matrix. Each element is 0 or 1, generated randomly.

Sample run:
```
Enter n : 3
0 1 0
0 0 0
1 1 1
```

## Idea
Without multidimensional arrays, represent the matrix as a 1D array of size `n*n`.
- `Math.random()` returns a double in `[0, 1)`, so `(int)(2 * Math.random())` is `0` or `1`.
- Print a newline whenever a row is complete: `(i + 1) % n == 0`.

## Solution
```java
public static int[] printMatrix(int n)
{
  int[] matrix = new int[n * n];
  for (int i = 0; i < matrix.length; i++)
  {
    matrix[i] = (int) (2 * Math.random());
    System.out.print(matrix[i] + " ");
    if ((i + 1) % n == 0)
      System.out.println();          // end of a row
  }
  return matrix;
}
```

---

# 6. Triangles

## Question
**(a)** Write a method to check if three real-valued sides `s1`, `s2`, `s3` can form a triangle.

**(b)** Use that method to check whether a valid triangle was input, and if so calculate its area.

## Idea

### (a) Triangle inequality
Each side must be smaller than the sum of the other two:

```
s1 < s2 + s3   and   s2 < s1 + s3   and   s3 < s1 + s2
```

(Checking all three is the safe version; if one side is the largest, only that side's check can fail.)

### (b) Heron's formula
```
s = (s1 + s2 + s3) / 2
area = sqrt( s(s - s1)(s - s2)(s - s3) )
```

## Solution
```java
public static boolean isValid(double s1, double s2, double s3)
{
  return (s1 < s2 + s3) && (s2 < s1 + s3) && (s3 < s1 + s2);
}

public static double area(double s1, double s2, double s3)
{
  if (!isValid(s1, s2, s3))
    return -1;                       // -1 signals an invalid triangle

  double s = (s1 + s2 + s3) / 2;
  return Math.sqrt(s * (s - s1) * (s - s2) * (s - s3));
}
```

> Note: sides should also be positive. Add `s1 > 0 && s2 > 0 && s3 > 0` to `isValid` if negative input is possible.

## Example
`area(3, 4, 5)` → `6.0`

---

# 7. Approximate the Square Root (Babylonian Method)

## Question
The Babylonian method approximates `sqrt(n)` by repeating:

```
nextGuess = (lastGuess + n / lastGuess) / 2
```

Start with any positive guess (e.g., 1). When `nextGuess` and `lastGuess` differ by less than a very small number (e.g., 0.0001), `nextGuess` is the approximation. Otherwise `nextGuess` becomes `lastGuess` and repeat.
Implement a method that returns the square root of `n`.

## Idea
Loop while `|lastGuess - nextGuess| >= 0.0001`, updating the guesses each iteration.

## Solution
```java
public static double squareRoot(double n)
{
  double lastGuess = 1;
  double nextGuess = (lastGuess + n / lastGuess) / 2;
  final double e = 0.0001;

  while (Math.abs(lastGuess - nextGuess) >= e)
  {
    lastGuess = nextGuess;
    nextGuess = (lastGuess + n / lastGuess) / 2;
  }
  return nextGuess;
}
```

## Example
| n  | Result    |
|----|-----------|
| 2  | ≈ 1.41421 |
| 25 | ≈ 5.0     |

> Valid for `n >= 0`. For negative `n` the method has no real result.

---

# 8. Game: Eight Queens

## Question
Place eight queens on a chessboard so that no two queens attack each other
(no two on the same row, column, or diagonal). Display one such solution.

Sample output:
```
|Q| | | | | | | |
| | | | |Q| | | |
| | | | | | | |Q|
| | | | | |Q| | |
| | |Q| | | | | |
| | | | | | |Q| |
| |Q| | | | | | |
| | | |Q| | | | |
```
(Hint: you may create more than one method.)

## Idea
The board is a 64-long `char[]` (index = `row * 8 + col`, empty squares hold a space).

The **index-difference tricks** (`|Q1 - Q2| % 8`, `% 9`) are a neat idea but are *not fully reliable*:
- `diff <= 7` does not mean "same row" (e.g., indices 7 and 8 differ by 1 but are on different rows).
- `% 9` only catches one diagonal direction; the other needs `% 7`, and even then wrap-around around the board edges gives false positives.
- Placing queens at random may loop for a very long time (or forever) without finding a full solution.

A more reliable approach is **backtracking**, placing exactly one queen per row:
1. Keep `cols[row]` = the column of the queen in that row (so no two share a row).
2. For each row, try columns `0..7`; a square is safe if no earlier queen has the same column
   (`cols[r] == col`) or the same diagonal (`|cols[r] - col| == row - r`).
3. If a row has no safe column, go back and move the previous queen (backtrack).
4. When all 8 rows are filled, put the queens on the `char[]` board and print it.

## Solution
```java
import java.util.Arrays;

public static void eightQueens()
{
  int[] cols = new int[8];            // cols[row] = column of the queen in that row
  solve(0, cols);

  char[] board = new char[64];
  Arrays.fill(board, ' ');            // empty squares
  for (int row = 0; row < 8; row++)
    board[row * 8 + cols[row]] = 'Q'; // place the queens

  printBoard(board);
}

// tries to place queens in rows row..7; returns true when all are placed
public static boolean solve(int row, int[] cols)
{
  if (row == 8)
    return true;                      // all queens placed

  for (int col = 0; col < 8; col++)
  {
    if (isSafe(row, col, cols))
    {
      cols[row] = col;
      if (solve(row + 1, cols))
        return true;
      // otherwise: backtrack and try the next column
    }
  }
  return false;                       // no safe square in this row
}

// checks (row, col) against the queens already placed in rows 0..row-1
public static boolean isSafe(int row, int col, int[] cols)
{
  for (int r = 0; r < row; r++)
  {
    if (cols[r] == col)                          // same column
      return false;
    if (Math.abs(cols[r] - col) == row - r)      // same diagonal
      return false;
  }
  return true;
}

public static void printBoard(char[] board)
{
  for (int i = 0; i < board.length; i++)
  {
    System.out.printf("|%c", board[i]);
    if ((i + 1) % 8 == 0)             // completed a row
      System.out.println("|");
  }
}
```

## Notes
- If you want a *different* solution each run, shuffle the order of columns tried in `solve` (or start by placing the first queen randomly and solve from there).
- Driver: `public static void main(String[] args) { eightQueens(); }`
