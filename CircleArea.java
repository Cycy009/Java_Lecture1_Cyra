// save as CircleArea.java
import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        final double PI = 3.14;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        double area = PI * r * r;
        System.out.println("Area = " + area);
        sc.close();
    }
}