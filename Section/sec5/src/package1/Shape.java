package package1;

public class Shape {
    public double width;
    public double length;

    // default constructor
    public Shape() {
        length = 10.0;
        width = 5.0;
    }

    // for rectangles
    public Shape(double l, double w) {
        length = l;
        width = w;
    }
    // for square shape
    public Shape(double l) {
        length=l;
        width=l;
    }

    public void printArea () {
        System.out.println("the area of the shape is "+this.length*this.width);

    }
    
}
