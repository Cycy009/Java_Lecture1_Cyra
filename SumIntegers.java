//save as SumIntegers.java

import java.util.Scanner;

public class SumIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int x = sc.nextInt();
        System.out.print("Enter second integer: ");
        int y = sc.nextInt();

        if (x > y) {
            System.out.println(x + " is larger.");
        } else if (y > x) {
            System.out.println(y + " is larger.");
        } else {
            System.out.println("Both are equal.");
        }
        sc.close();
    }
}