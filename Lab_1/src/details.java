import java.util.Scanner;

public class details {
    public static void main(String[] Args) {
        Scanner scanner= new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your roll number: ");
        int roll = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter your section: ");
        String sec = scanner.nextLine();
        System.out.print("Enter your branch: ");
        String branch = scanner.nextLine();

        System.out.println("Name " + name);
        System.out.println("Roll " + roll);
        System.out.println("Section " + sec);
        System.out.println("branch " + branch);

        scanner.close();
    }
}
