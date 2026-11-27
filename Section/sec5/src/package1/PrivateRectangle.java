package package1;

// Slide 39: private modifier example
public class PrivateRectangle {
    private double length;
    private double width;

    public void setLength(double a) {
        this.length = a;
    }

    public double getLength() {
        return length;
    }
    public void setWidth(double b) {
        this.width= b;
    }
    public double getWidth() {
        return this.width;
    }
}
