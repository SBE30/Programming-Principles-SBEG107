import java.util.Scanner;
public class SwitchCase {
    
    public static void main(String[] args) throws Exception {
        // byte expression = 10;

        // switch(expression) {
        //     case 200: // COMPILATION ERROR! 
        //             // 200 is treated as an int literal. It cannot fit into a byte
        //             // without explicit casting, so the compiler rejects it.
        //         System.out.println("Success");
        //         break;
        // }

        int expression2 = 1100000;

        switch(expression2) {
            case 10: 
                System.out.println("Success");
                break;
        }


        // un-intentional fall through
        int x=1; // no break statement in the case block, so the control will fall through to the next case block
        switch(x) {
            case 1:
                System.out.println("One");

            case 2:
                System.out.println("Two");
            default:
                System.out.println("Default");
        }

        //intentional fall through 
        String day = "Saturday";

        switch (day) {
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println("It's a weekday. Time to work!");
                break;
                
            case "Saturday":
            case "Sunday": 
                System.out.println("It's the weekend! Relax."); 
                break;
        }

        char choice;
        int num1, num2,result;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Choose: ");
        System.out.println("a. Addition");
        System.out.println("b. Subtraction");   
        choice = scanner.next().charAt(0);
        switch(choice) {
            case 'a':
                System.out.print("Enter first number: ");
                num1 = scanner.nextInt();   

                System.out.print("Enter second number: ");
                num2 = scanner.nextInt();

                result = num1 + num2;
                System.out.println("Result: " + result);
                break;
            case 'b':
                System.out.print("Enter first number: ");
                num1 = scanner.nextInt();   

                System.out.print("Enter second number: ");
                num2 = scanner.nextInt();

                result = num1 - num2;
                System.out.println("Result: " + result);
                break;
            default:
                System.out.println("Invalid choice.");
        }

    }
}
