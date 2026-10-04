import java.util.Scanner;
public class HelloWorld {
    
    
    public static void main(String[] args) {
        System.out.println("Hello, VS Code!");
        //////////String
        
        String txt = "Hello World";
        System.out.println(txt);
        System.out.println(txt.length());
        System.out.println(txt.toUpperCase());
        System.out.println(txt.toLowerCase());
        System.out.println(txt.indexOf("W"));
        System.out.println(txt);
        
        txt="please locate where locate occurs";
        System.out.println(txt.indexOf("locate"));
        String firstName = "John";
        String lastName = "Doe";

        System.out.println(firstName.concat(lastName));
        System.out.println(firstName+lastName);

        //// string comaprison 
        String a = "Hello";
        String b = "Hello";
        String c = "hello";
        System.out.println(a.equals(b));
        System.out.println(a.equals(c));
        System.out.println(a.equalsIgnoreCase(c));

        if (a==b) {
            System.out.println("a and b are equal");
        } else {
            System.out.println("a and b are not equal");
        }

        //// numbers
        int x = 11, y=2;
        float z=x/y; // it applies integer division and then converts to float
        System.out.println(z);

        /// solution is casting 
        float z1 = (float) x / y; // Cast x to float first
        System.out.println(z1); 

        ////Math class
        double x1=2, y1=3, x2=10, y2=20;
        double dist = Math.sqrt(Math.pow(x1-x2,2)+Math.pow(y2-y1,2));
        System.out.println(dist);
        // casting
        int d=5;
        char e= '5';
        d= e;
        System.out.println(d);
        d=53;
        e= (char) d;
        System.out.println(e);
    }
}
