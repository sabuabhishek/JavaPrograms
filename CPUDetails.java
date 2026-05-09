import java.util.Scanner;

class CPU {
    int price;

    class Processor {
        int cores;
        String manufacturer;

        void read() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Number of Cores: ");
            cores = sc.nextInt();

            System.out.print("Enter Processor Manufacturer: ");
            manufacturer = sc.next();
        }

        void display() {
            System.out.println("Processor Cores: " + cores);
            System.out.println("Processor Manufacturer: " + manufacturer);
        }
    }

    static class RAM {
        int memory;
        String manufacturer;

        void read() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter RAM Memory: ");
            memory = sc.nextInt();

            System.out.print("Enter RAM Manufacturer: ");
            manufacturer = sc.next();
        }

        void display() {
            System.out.println("RAM Memory: " + memory + " GB");
            System.out.println("RAM Manufacturer: " + manufacturer);
        }
    }
}

public class CPUDetails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CPU cpu = new CPU();

        System.out.print("Enter CPU Price: ");
        cpu.price = sc.nextInt();

        CPU.Processor p = cpu.new Processor();
        p.read();

        CPU.RAM r = new CPU.RAM();
        r.read();

        System.out.println("\nCPU Price: " + cpu.price);

        p.display();
        r.display();
    }
}