package Graphics;

public class Square implements Shape {

    int s;

    public Square(int s) {
        this.s = s;
    }

    public double area() {
        return s * s;
    }
}