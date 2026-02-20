import java.util.Scanner;

public class leapmonth {

    public static void main(String[] args) {

        // Declare variables
        try (Scanner input = new Scanner(System.in)) {
            // Declare variables
            int year;
            int month;
            boolean isLeapMonth;
            
            // Input from user
            System.out.print("Enter year: ");
            year = input.nextInt();
            
            System.out.print("Enter month (1-12): ");
            month = input.nextInt();
            
            // Leap month condition
            isLeapMonth = (year % 4 == 0);
            isLeapMonth = isLeapMonth && (year % 100 != 0);
            isLeapMonth = isLeapMonth || (year % 400 == 0);
            
            // Output result
            if (isLeapMonth)
                System.out.println("The month is in a leap year (Leap Month).");
            else
                System.out.println("The month is NOT in a leap year.");
        }
    }
}