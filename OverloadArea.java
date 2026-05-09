import java.util.Scanner;

class Shape {

    double area(double r) {
        return 3.14 * r * r;
    }

    int area(int s) {
        return s * s;
    }

    int area(int l, int b) {
        return l * b;
    }
}

public class OverloadArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Shape obj = new Shape();

        System.out.print("Enter Radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter Side of Square: ");
        int s = sc.nextInt();

        System.out.print("Enter Length and Breadth: ");
        int l = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Area of Circle = " + obj.area(r));
        System.out.println("Area of Square = " + obj.area(s));
        System.out.println("Area of Rectangle = " + obj.area(l, b));
    }
}