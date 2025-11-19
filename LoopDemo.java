// Save as LoopDemo.java
public class LoopDemo {
    public static void main(String[] args) {
        System.out.println("for loop 1..5");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        System.out.println("while loop 1..5");
        int w = 1;
        while (w <= 5) {
            System.out.print(w + " ");
            w++;
        }
        System.out.println("\n");

        System.out.println("do-while loop 1..5");
        int d = 1;
        do {
            System.out.print(d + " ");
            d++;
        } while (d <= 5);
        System.out.println();
    }
}