import java.util.Scanner;
import Graphics.*;

public class TestGraphics  {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Rectangle");
        System.out.println("2.Triangle");
        System.out.println("3.Square");
        System.out.println("4.Circle");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        switch (ch) {

            case 1:
                System.out.print("Enter l and b: ");
                Rectangle r = new Rectangle(sc.nextInt(), sc.nextInt());
                System.out.println("Area = " + r.area());
                break;

            case 2:
                System.out.print("Enter b and h: ");
                Triangle t = new Triangle(sc.nextInt(), sc.nextInt());
                System.out.println("Area = " + t.area());
                break;

            case 3:
                System.out.print("Enter side: ");
                Square s = new Square(sc.nextInt());
                System.out.println("Area = " + s.area());
                break;

            case 4:
                System.out.print("Enter radius: ");
                Circle c = new Circle(sc.nextDouble());
                System.out.println("Area = " + c.area());
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}