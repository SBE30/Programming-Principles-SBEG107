package package1;

// Slide 5, 8, 10, 14, 18, 21, 27, 39, 41, 43
public class Rectangle {
    public double width = 20;
    public double length = 0;
    private String sss = new String();

    // Slide 27: static attribute shared by every object
    public static int count = 0;

    public int count2;

    // Slide 8-9: default constructor
    public Rectangle() {
        length = 10.0;
        width = 5.0;
        count++;
        count2++;
    }
    

    // Slide 10, 14: constructor with parameters
    public Rectangle(double l, double w) {
        length = l;
        width = w;
        count++;
        count2++;
    }

    // Slide 21: copy constructor
    public Rectangle(Rectangle sourceObject) {
        this.length = sourceObject.length;
        this.width = sourceObject.width;
        this.sss = sourceObject.sss;
        count++;
        count2++;
    }
    
    public int getCount2(){
        return count2;
    } 

    public void changeValue(Rectangle source){
        this.sss=source.sss;
    }

    public void setString(String str){
        this.sss = str;
    }
    public String getString(){
        return sss;
    }
    public void setLength(double l) {
        length = l;
    }

    public void setWidth(double w) {
        width = w;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
    // Slide 16 adding
    public Rectangle add(Rectangle rec) {
        Rectangle result = new Rectangle();
        result.length = this.length + rec.length;
        result.width = this.width + rec.width;
        return result;
    }

    // Slide 18-19: compare the values of two objects
    public boolean isEqual(Rectangle rec) {
        if (this.length == rec.length && this.width == rec.width) {
            return true;
        }
        return false;
    }



    // Slide 28: static method
    public static int getCount() {
        return count;
    }
    public void dummy(double length, double width) {
        this.length = length;
        this.width = width;
    }



    /* Slide 10-12: possible constructor-overloading compilation examples.
       They are commented out because Java cannot overload constructors when
       the parameter signature is identical, and the same parameter types
       with only different parameter names do not create a unique signature.
    public Rectangle(double l, double w) {}
    public Rectangle(double widthValue, double lengthValue) {}
    */
}
