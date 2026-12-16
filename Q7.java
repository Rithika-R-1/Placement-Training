
import java.util.Scanner;

class Q7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String date = sc.next();

        String[] parts = date.split("/");

        if (parts.length != 3) {
            System.out.println("Invalid Date");
            return;
        }

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean leap = (year % 400 == 0) ||
                       (year % 4 == 0 && year % 100 != 0);

        int[] days = {31, 28, 31, 30, 31, 30,
                      31, 31, 30, 31, 30, 31};

        if (leap) {
            days[1] = 29;
        }

        if (year > 0 && month >= 1 && month <= 12 &&
            day >= 1 && day <= days[month - 1]) {
            System.out.println("Valid Date");
        } else {
            System.out.println("Invalid Date");
        }
    }
}
