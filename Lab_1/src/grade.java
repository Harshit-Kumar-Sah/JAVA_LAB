import java.util.Scanner;

public class grade {
    public static void main(String[] Args) {
        Scanner scanner = new Scanner(System.in);

        int num;
        System.out.print("Enter the marks (between 100 and 0): ");
        num = scanner.nextInt();

        if(num <= 100 && num >= 90) {
            System.out.println("Grade is O");
        }
        else if (num < 90 && num >= 80) {
            System.out.println("Grade is E");
        } else if(num < 80 && num >= 70) {
            System.out.println("Grade is A");
        }
        else if(num < 70 && num >= 60) {
            System.out.println("Grade is B");
        }
        else if(num < 60 && num >= 50) {
            System.out.println("Grade is C");
        }
        else if((num >= 100) || (num < 0)) {
            System.out.println("Enter valid marks");
        }
        else {
            System.out.println("Fail");
        }

        scanner.close();
    }

}
