// Save as EvenOdd.java
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        int rem = Math.abs(n % 2); // 0 or 1
        switch (rem) {
            case 0:
                System.out.println(n + " is even.");
                break;
            case 1:
                System.out.println(n + " is odd.");
                break;
            default:
                System.out.println("Unexpected result.");
        }
        sc.close();
    }
}