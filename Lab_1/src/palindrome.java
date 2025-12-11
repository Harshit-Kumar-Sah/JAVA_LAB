import java.util.Scanner;

public class palindrome {
    public static void main(String[] Args) {
        Scanner scanner = new Scanner(System.in);

        int num;
        System.out.print("Enter a number to check for palindrome: ");
        num = scanner.nextInt();

        int newNum = 0;
        int check = num;
        while (num != 0) {
            int temp = num % 10;
            num /= 10;
            newNum = newNum *10 + temp;
        }

        if(check == newNum) {
            System.out.println("Number is Palindrome");
        }
        else {
            System.out.println("Number is not Palindrome");
        }

        scanner.close();
    }
}
