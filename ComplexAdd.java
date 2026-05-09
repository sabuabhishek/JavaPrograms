import java.util.Scanner;

class Complex {
    int real, imag;

    void read() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Real Part: ");
        real = sc.nextInt();

        System.out.print("Enter Imaginary Part: ");
        imag = sc.nextInt();
    }

    void add(Complex c1, Complex c2) {
        real = c1.real + c2.real;
        imag = c1.imag + c2.imag;
    }

    void display() {
        System.out.println("Result = " + real + " + " + imag + "i");
    }
}

public class ComplexAdd {
    public static void main(String[] args) {

        Complex c1 = new Complex();
        Complex c2 = new Complex();
        Complex result = new Complex();

        System.out.println("Enter First Complex Number");
        c1.read();

        System.out.println("Enter Second Complex Number");
        c2.read();

        result.add(c1, c2);

        result.display();
    }
}