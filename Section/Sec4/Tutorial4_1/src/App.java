import java.util.ArrayList;
import java.util.Scanner;
// import MeterConversion;
public class App {
    public static void main(String[] args) throws Exception {
        int array [] [] = new int [3][4];
        System.out.println("size of the array: " + array.length); // output is 3 because the array has 3 rows
        System.out.println("number of rows: " + array.length);  // output is 3 because the array has 3 rows
        System.out.println("number of columns: " + array[0].length); // output is 4 because the first row has 4 columns

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        System.out.println("number before filling: " + numbers);
        System.out.println("size before filling: " + numbers.size());
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);
        numbers.add(9);
        numbers.add(10);
        numbers.add(11);
        System.out.println("number after filling: " + numbers);
        System.out.println("size after filling: " + numbers.size());
        // specifying the initial size of the arraylist
        ArrayList<Integer> numbers2 = new ArrayList<Integer>(11);
        System.out.println("number2 before filling: " + numbers2);
        System.out.println("size2 before filling: " + numbers2.size());

        // methods of the arraylist class
        ArrayList<String> cars = new ArrayList<String>(); // Create an ArrayList object
        // .add()
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        // .get()
        System.out.println(cars.get(0));
        // .set()
        cars.set(0, "Opel");
        System.out.println(cars.get(0));    
        System.out.println("Elements are: " + cars);
        // .remove()
        cars.remove(0);
        System.out.println("Elements after removing the first element are: " + cars); 
        // .contains()
        System.out.println("Does the arraylist contain BMW? " + cars.contains("BMW"));
        // .indexOf()
        System.out.println("Index of BMW is: " + cars.indexOf("BMW"));
        // .lastIndexOf()
        System.out.println("Last index of BMW is: " + cars.lastIndexOf("BMW"));
        // .size()
        System.out.println("Size of the arraylist is: " + cars.size()); 
        // .clear()
        cars.clear();
        System.out.println("Elements after clearing are: " + cars);
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        // .toArray()
        String[] carsArray = new String[cars.size()];
        cars.toArray(carsArray);
        System.out.println("Elements in the array are: ");
        for (String car : carsArray) {
            System.out.println(car);
        }



        // methods
        System.out.println("Result of fun(5): " + fun(5));
        // error
        // System.out.println("Result of fun(10): " + fun());

        // DIY: method to convert meters to feet and inches.
        Scanner input = new Scanner(System.in);
        System.out.println("Enter length in meters: ");
        double meter = input.nextDouble();
        // Call a method from another class.
        double[] convertedLengths = MeterConversion.convertLength(meter);
        System.out.println(meter + " meters is equal to " 
        + convertedLengths[0] + " feet and " + convertedLengths[1] + " inches.");
        input.nextLine();
        System.out.println("Enter a string to count vowels: ");
        String str = input.nextLine();
        int vowelCount1 = CountVowels.countVowels1(str);
        int vowelCount2 = CountVowels.countVowels2(str);
        System.out.println("Vowel count (method 1): " + vowelCount1);
        System.out.println("Vowel count (method 2): " + vowelCount2);

    }

        
    // Methods are blocks of code that perform a specific task. 
    // A method can take parameters and return a value. 
    // The return type of a method is specified before the method name. 
    // If a method does not return a value, the return type is void.
    public static int fun(int x) {
        return x;
    }

    // default paramaeter value is not allowed in java
    // public static int fun(int x=0) {
    //     return x;
    // }

    //overlaoding
    public int sum(int a, int b) {
        return a + b;
    }
    public int sum(int a, int b, int c) {
        return a + b + c;
    }
    public double sum(double a, double b) {
        return a + b;
    }
    // // adding static keyword does not create method overloading.
    // public static int sum(int a, int b) {
    //     return a + b;
    // }

    // Changing only the return type does not create method overloading.
    // public double sum(int a, int b){
    //     return a + b;
    // }



    public int sum (int a, double b) {
        return a + (int)b;
    }
    public int sum (double a, int b) {
        return (int)a + b;
    }

    public void display(int x) {
        System.out.println("Instance method");
    }

    public static void display(String x) {
        System.out.println("Static method");
    }
    
    public double product(int a, double b) {
        return a * b;
    }
    public double product(double a, int b) {
        return a * b;
    }
}
