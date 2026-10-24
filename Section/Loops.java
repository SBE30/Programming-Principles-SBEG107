import java.util.Scanner;
public class Loops {
        public static void main(String[] args) {
            // for loop
            for(int i=0;i<5;i++){
                System.out.println("for loop iteration: " + i);
            }

            // while loop
            int j=0;
            while(j<5){
                System.out.println("while loop iteration: " + j);
                j++;
            }

            // do-while loop
            int k=0;
            do{
                System.out.println("do-while loop iteration: " + k);
                k++;
            }while(k<5);


        // break example
        int x=10;
        while(x<20){
            
            if(x==15){
                break;
            }
            System.out.println("x value: " + x);
            x++;
            
        }
        System.out.println("Exited the loop at x value: " + x);

        // continue example
        int y=10;
        while(y<20){
            if(y==15){
                y++;
                continue;
            }
            System.out.println("y value: " + y);
            y++;
        }
        System.out.println("Exited the loop at y value: " + y);

        // Write a program to get a number N from the user, and check if it is positive and odd, 
        // it should print the summation of the numbers from 1 to N. 
        // Otherwise: it should display error message “Entered number is not an odd positive number” and exit the program.

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number > 0 && number % 2 != 0) {
            int sum = 0;
            for (int i = 1; i <= number; i++) {
                sum += i;
            }
            System.out.println("The summation of numbers from 1 to " + number + " is: " + sum);
        } else {
            System.out.println("Entered number is not an odd positive number");
        }

        //  Write a program that calculates and prints out the Average grade for up to 3 students 
        // provided by the user or ends the program by entering -1. If the first entry is -1 , 
        // display “No grades are entered”
        // correct this piece of code
        Scanner input = new Scanner(System.in);
        int totalGrades = 0;
        boolean stop = false;
        int count = 0;
        do {
            System.out.print("Enter grade for student (or -1 to finish): ");
            count++;
            int grade = input.nextInt();
            if (grade == -1) {
                stop = true;
                count --;
                break;
            } if (count ==3) {
                stop = true;
                totalGrades += grade;
                break;

            }
            totalGrades += grade;
            
        } while (!stop);
        double average = (double)  totalGrades / count;
        System.out.println("Average grade: " + average);
    }
    
}
