package package2;
import package1.Rectangle;
import package1.ProtectedRectangle;

// Slides 39-44
public class Main2 {
    public static void main(String[] args) {
        




        Rectangle rec = new Rectangle();


        // System.out.println("Slide 36 - public fields are accessible:");
        // System.out.println("length: " + rec.length);
        // System.out.println("width: " + rec.width);
        // rec.setLength(80.0);
        // rec.setWidth(60.0);
        // System.out.println("Slide 36 - after setters:");
        // System.out.println("length: " + rec.length);
        // System.out.println("width: " + rec.width);
        ProtectedRectangle protectedRectangle = new ProtectedRectangle();
        protectedRectangle.length = 10;
        protectedRectangle.width=10;
        protectedRectangle.count = 1;

  

    }
}


