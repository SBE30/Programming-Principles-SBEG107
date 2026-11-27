package package1;

// Slides 5, 10, 15, 18-24
public class Main {
    public static void main(String[] args) {
        Rectangle rec1 = new Rectangle();
        System.out.println("Slide 5 - initial length: " + rec1.length);


        rec1.setLength(10.0);
        rec1.setWidth(5.0);
        System.out.println("Slide 5 - length: " + rec1.length);
        rec1.dummy(2,2);
        System.out.println(rec1.getLength());

        // Slide 10: constructor overloading
        Rectangle rec2 = new Rectangle(20.0, 15.0);
        System.out.println("Slide 10 - rec1: " + rec1.getLength() + " " + rec1.getWidth());
        System.out.println("Slide 10 - rec2: " + rec2.getLength() + " " + rec2.getWidth());
        // slide 10: constructor overloading
       
        Shape rect = new Shape(20, 30);
        System.out.println("Constructor overlaoding example:, the rectagnle length "
        + rect.length + " the width equals " + rect.width);
        
        Shape squ = new Shape(20);
        System.out.println("Constructor overlaoding example:, the square length "
        + squ.length + " the width equals " + squ.width);

        squ.printArea();
        rect.printArea();
        // slide 16
        Rectangle added2Rectangles = rec1.add(rec2);
        System.out.println(added2Rectangles.getLength());
        System.out.println(added2Rectangles.getWidth());


        // Slide 18-19: == compares addresses; isEqual compares values
        Rectangle obj1 = new Rectangle(40.0, 20.0);
        Rectangle obj2 = new Rectangle(40.0, 20.0);
        if(obj1==obj2) {
            System.out.println("Equal");
        } else {
            System.out.println("not equal");
        }
        // to compare two rectangles you need to ccompare length and width of each one 
        if(obj1.isEqual(obj2)) {
            System.out.println("Equal");
        } else {
            System.out.println("not equal");
        }

        // Slide 20: assignment copies only the reference/address
        Rectangle rec3 = obj1;
        obj1.setLength(100.0);
        System.out.println("Slide 20 - rec3.length: " + rec3.getLength());

        // Slide 21: copy constructor creates a separate object
        obj1.setString("obj1sss");

        Rectangle deepCopy = new Rectangle(obj1);
        System.out.println("Slide 21 - obj1 Length: " + obj1.getLength());
        System.out.println("Slide 21 - deepCopy Length: " + deepCopy.getLength());
        obj1.setLength(200.0);
        obj1.setString("newValue");
        System.out.println("Slide 21 - obj1 Length: " + obj1.getLength());
        System.out.println("Slide 21 - deepCopy: " + deepCopy.getLength());
        deepCopy.changeValue(obj1);
        System.out.println("valueessss "+ deepCopy.getString());

        // Slide 24: pass an object to a method
        Rectangle passed = new Rectangle(10.0, 5.0);
        System.out.println("Slide 24 - before fun: " + passed.getLength() + " " + passed.getWidth());
        fun(passed);
        System.out.println("Slide 24 - after fun: " + passed.getLength() + " " + passed.getWidth());

        // Slide 27-28: static attribute and method

        System.out.println("Slide 27-28 - count: " + Rectangle.count);


        System.out.println("Slide 27-28 - count: " + Rectangle.getCount());
        // // you cannot call non static public attributes of a class
        // System.out.println(Rectangle.length);
        // System.out.println(Rectangle.width);

        // // slide 29
        // System.out.println(Rectangle.getCount2());
        // System.out.println(Rectangle.count2);

        System.out.println("the output is " +passed.getCount2());

        // slide 31
        // slide 32, change x to static then call Scope.demonstrate();
        Scope.demonstrate();

        // slide 33 
        Addition adder = new Addition();
        int s1 = adder.addTwoInt(10, 10);
        System.out.println("Summation from Addition : "+ s1);

        int s2 = Addition2.addTwoInt(12, 10);
        System.out.println("Summation from Addition2 : "+ s2);

        // access modifiers
        PrivateRectangle rec1PrivateRectangle = new PrivateRectangle();
        System.out.println("the length of the rectangle can be accessed through getter "+ rec1PrivateRectangle.getLength());
        // System.out.println("the length of the rectangle can be accessed directly"+ rec1PrivateRectangle.length);

        // slide 37 to 39
        ProtectedRectangle protectedRectangle = new ProtectedRectangle();
        protectedRectangle.length = 10;
        protectedRectangle.width = 10;
        protectedRectangle.count = 1;

   

    }

    // Slide 24
    public static void fun(Rectangle obj) {
        obj.setLength(60.0);
        obj.setWidth(10.0);
    }
}
