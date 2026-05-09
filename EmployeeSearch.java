import java.util.Scanner;

class Employee {
    int eNo;
    String eName;
    double eSalary;

    void read() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Number: ");
        eNo = sc.nextInt();

        System.out.print("Enter Employee Name: ");
        eName = sc.next();

        System.out.print("Enter Salary: ");
        eSalary = sc.nextDouble();
    }

    void display() {
        System.out.println("Employee Number: " + eNo);
        System.out.println("Employee Name: " + eName);
        System.out.println("Salary: " + eSalary);
    }
}

public class EmployeeSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Employees: ");
        int n = sc.nextInt();

        Employee emp[] = new Employee[n];

        for (int i = 0; i < n; i++) {
            emp[i] = new Employee();

            System.out.println("\nEnter Employee " + (i + 1) + " Details");
            emp[i].read();
        }

        System.out.print("\nEnter Employee Number to Search: ");
        int search = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (emp[i].eNo == search) {
                System.out.println("\nEmployee Found");
                emp[i].display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Employee Not Found");
    }
}