import java.util.Scanner;
public class Order {
    public static void main(String[] args) throws Exception {
        int num1, num2, num3;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        num1 = scanner.nextInt();   

        System.out.print("Enter second number: ");
        num2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        num3 = scanner.nextInt();

        int temp;
        if(num1>num2){
            temp=num2;
            num2=num1;
            num1=temp;
        } 
        if(num2>num3){
            temp=num3;
            num3=num2;
            num2=temp;
        }
         if(num1>num2){
            temp=num2;
            num2=num1;
            num1=temp;
         }
         System.out.println("Numbers in ascending order: " + num1 + ", " + num2 + ", " + num3);

    }
    
}
