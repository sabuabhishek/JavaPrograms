import java.util.Scanner;

interface Shape {

    void area();

    void perimeter();
}

class Circle implements Shape {

    double r;

    Circle(double r) {
        this.r = r;
    }

    public void area() {
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }

    public void perimeter() {
        System.out.println("Perimeter of Circle = " + (2 * 3.14 * r));
    }
}

class Rectangle implements Shape {

    int l, b;

    Rectangle(int l, int b) {
        this.l = l;
        this.b = b;
    }

    public void area() {
        System.out.println("Area of Rectangle = " + (l * b));
    }

    public void perimeter() {
        System.out.println("Perimeter of Rectangle = " + (2 * (l + b)));
    }
}

class Square implements Shape {

    int s;

    Square(int s) {
        this.s = s;
    }

    public void area() {
        System.out.println("Area of Square = " + (s * s));
    }

    public void perimeter() {
        System.out.println("Perimeter of Square = " + (4 * s));
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Square");

        System.out.print("Enter Your Choice: ");
        int ch = sc.nextInt();

        switch (ch) {

            case 1:

                System.out.print("Enter Radius: ");
                double r = sc.nextDouble();

                Circle c = new Circle(r);

                c.area();
                c.perimeter();

                break;

            case 2:

                System.out.print("Enter Length: ");
                int l = sc.nextInt();

                System.out.print("Enter Breadth: ");
                int b = sc.nextInt();

                Rectangle rect = new Rectangle(l, b);

                rect.area();
                rect.perimeter();

                break;

            case 3:

                System.out.print("Enter Side: ");
                int s = sc.nextInt();

                Square sq = new Square(s);

                sq.area();
                sq.perimeter();

                break;

            default:

                System.out.println("Invalid Choice");
        }
    }
}