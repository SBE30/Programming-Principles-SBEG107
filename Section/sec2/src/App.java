import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        int x=4;
        if (x%2==0)
            System.out.println("Even");
        System.out.println("End");

        x= 5;
        if (x%2==0)
            System.out.println("Even");
        System.out.println("End");

// from line 3 to 8 we can do the following instead
        int[] arr = {4,5};
        for(int i=0; i< arr.length; i++) {
            x = arr[i];
            if (x%2==0) {
                System.out.println("Even");
            }
        System.out.println("End");
        } 

        // if-else statement
        int y=4;
        if (y%2==0) {
            System.out.println("y is Even");
        } else {
            System.out.println("y is Odd");
        }

        // if -else if - else statement
        int z=5, a = 10;
        if (z==a) {
            System.out.println("z is equal to a");
        } else if (z>a) {
            System.out.println("z is greater than a");
        } else {
            System.out.println("z is less than a");
        }
       // Ternary operator
        int b = 10;
        String result = (b%2==0) ? "b is Even" : "b is Odd";
        System.out.println(result);

        // nested if statement
        //A program that accept an integer number from the user ,in case the number is Positive,check and print out whether it is Evenor Oddnumber
        int num;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num = scanner.nextInt();
        if (num > 0) {  
            if (num % 2 == 0) {
                System.out.println(num + " is a positive even number.");
            } else {
                System.out.println(num + " is a positive odd number.");
            }
        } else if (num < 0) {
            System.out.println(num + " is a negative number.");
        } else {
            System.out.println("The number is zero.");
        }

        int c = 7, d=6, e=6;
        if(c>d && d--<e) {
            System.out.println("c is greater than d and d is less than z");
        } else {
            System.out.println("Condition not met");
        }

        c = 7;
        d=6; 
        e=6;
        if(c>d && --d<e) {
            System.out.println("c is greater than d and d is less than z");
        } else {
            System.out.println("Condition not met");
        }

        c=6;
        d=7;
        e=6;
        if(c>d || d--<e) {
            System.out.println("x is greater than y or y is less than z");
        } 
        System.out.printf("c=%d, d=%d, e=%d", c, d, e);

        


    }
}
