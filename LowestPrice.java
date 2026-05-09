import java.util.Scanner;

class Product {
    int pcode;
    String pname;
    double price;

    void read() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product Code: ");
        pcode = sc.nextInt();

        System.out.print("Enter Product Name: ");
        pname = sc.next();

        System.out.print("Enter Product Price: ");
        price = sc.nextDouble();
    }

    void display() {
        System.out.println("Product Code: " + pcode);
        System.out.println("Product Name: " + pname);
        System.out.println("Price: " + price);
    }
}

public class LowestPrice {
    public static void main(String[] args) {

        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();

        System.out.println("Enter details of Product 1");
        p1.read();

        System.out.println("Enter details of Product 2");
        p2.read();

        System.out.println("Enter details of Product 3");
        p3.read();

        Product low = p1;

        if (p2.price < low.price)
            low = p2;

        if (p3.price < low.price)
            low = p3;

        System.out.println("\nProduct with Lowest Price:");
        low.display();
    }
}