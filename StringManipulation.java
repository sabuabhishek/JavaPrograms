import java.util.Scanner;

public class StringManipulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First String: ");
        String str1 = sc.nextLine();

        System.out.println("\nLength = " + str1.length());

        System.out.println("Uppercase = " + str1.toUpperCase());

        System.out.println("Lowercase = " + str1.toLowerCase());

        String rev = "";

        for (int i = str1.length() - 1; i >= 0; i--) {
            rev = rev + str1.charAt(i);
        }

        System.out.println("Reversed String = " + rev);

        System.out.println("Substring (0 to 4) = "
                + str1.substring(0, 4));

        System.out.print("\nEnter Another String: ");
        String str2 = sc.nextLine();

        System.out.println("Concatenated String = "
                + str1.concat(str2));

        int result = str1.compareTo(str2);

        System.out.println("\ncompareTo Result = " + result);

        if (result == 0)
            System.out.println("Both Strings are Equal");

        else if (result > 0)
            System.out.println("First String is Greater");

        else
            System.out.println("Second String is Greater");
    }
}