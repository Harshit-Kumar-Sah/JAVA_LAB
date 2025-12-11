import java.util.Scanner;

public class name {
    public static void main(String[] Args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.println(lastName + " " + firstName);

        scanner.close();
    }
}
