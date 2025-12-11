import java.util.Scanner;

public class weekDay {
    public static void main(String[] Args) {
        Scanner scanner = new Scanner(System.in);

        int weekDay;
        System.out.print("Enter the number of the day (1-7): ");
        weekDay = scanner.nextInt();

        switch (weekDay) {
            case 1 :
                System.out.println("The day is Sunday");
                break;
            case 2 :
                System.out.println("The day is Monday");
                break;
            case 3 :
                System.out.println("The day is Tuesday");
                break;
            case 4 :
                System.out.println("The day is Wednesday");
                break;
            case 5 :
                System.out.println("The day is Thursday");
                break;
            case 6 :
                System.out.println("The day is Friday");
                break;
            case 7 :
                System.out.println("The day is Saturday");
                break;
            default :
                System.out.println("Enter valid number");
        }


        scanner.close();
    }
}
