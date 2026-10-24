public class App {
    public static void main(String[] args) throws Exception {
        // Initialize an array of integers with a size of 10
        int[] N= new int[10];

       // initialize the array with a constant variable of vlue 10;
        final int ASIZE=10; 
        int [] N2=new int [ASIZE];

        // initialization of the array with a variable of value 10;
        int size=10;
        int [] N3=new int [size];

        // initialization of the array with an expression of value 10;
        int i=0;
        int [] N4=new int [i+5];

        // This will throw NegativeArraySizeException
        // int Asize=-1;
        // int[] N5=new int [Asize]; 

        // This will throw ArrayIndexOutOfBoundsException
        int z= 12;
        int[] N6=new int[z];
        // This will throw ArrayIndexOutOfBoundsException
        // N6[12]=100;
        // SOLUTION
        N6[11]=100;
        
        

        int numbers[]={1,2,3};
        System.out.println(numbers.length);

        //printing an array elements using for loop
        for(int j=0;j<numbers.length;j++){
            System.out.println(numbers[j]);
        }
        // better way to print an array elements using for-each loop
        for(int num:numbers){
            System.out.println(num);
        }
        // third way to print an array elements
        int arrayLnegth=numbers.length;
        for(int j=0;j<arrayLnegth;j++){
            System.out.println(numbers[j]);
        }

        // array index out of bounds
        // for(int j=0;j<=numbers.length;j++){
        //     System.out.println(numbers[j]);
        // }

        // 
        int numbers1[]={1,2,3};
        int numbers2[]=numbers1;
        int [] numbers3=numbers1;
        System.out.println("array 1 " + numbers1);
        System.out.println("array 2 " + numbers2);
        System.out.println("array 3 " + numbers3);


        numbers1[0]=100;


        System.out.println("first element of numbers1 array" + numbers1[0]);    
        System.out.println("first element of numbers2 array" + numbers2[0]);
        System.out.println("first element of numbers3 array" + numbers3[0]);
        

 

    }
}
