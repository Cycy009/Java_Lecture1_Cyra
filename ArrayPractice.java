// Save as ArrayPractice.java
import java.util.Arrays;

public class ArrayPractice {
    public static void main(String[] args) {
        // one-dimensional array
        int[] oneD = {2, 4, 6, 8, 10};
        System.out.println("One-dimensional array elements:");
        for (int i = 0; i < oneD.length; i++) {
            System.out.println("oneD[" + i + "] = " + oneD[i]);
        }

        // two-dimensional array
        int[][] twoD = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println("\nTwo-dimensional array elements:");
        for (int i = 0; i < twoD.length; i++) {
            for (int j = 0; j < twoD[i].length; j++) {
                System.out.println("twoD[" + i + "][" + j + "] = " + twoD[i][j]);
            }
        }

        // quick prints
        System.out.println("\noneD as string: " + Arrays.toString(oneD));
    }
}