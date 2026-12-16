
import java.util.Scanner;

class Q2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if (a >= b && a >= c && a >= d) {
            System.out.println("Maximum: " + a);
        } else if (b >= c && b >= d) {
            System.out.println("Maximum: " + b);
        } else if (c >= d) {
            System.out.println("Maximum: " + c);
        } else {
            System.out.println("Maximum: " + d);
        }
    }
}
