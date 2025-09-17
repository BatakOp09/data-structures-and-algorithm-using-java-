public class Solution {
    // Function to print diamond pattern
    public static void pattern9(int n) {
        erectPyramid(n);
        invertedPyramid(n);
    }

    private static void erectPyramid(int n) {
        // Outer loop for rows
        for (int i = 0; i < n; i++) {
            // Print spaces
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            // Move to next row
            System.out.println();
        }
    }

    private static void invertedPyramid(int n) {
        // Start from i = 1 to avoid repeating the middle row
        for (int i = 1; i < n; i++) {
            // Print spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int j = 0; j < 2 * n - (2 * i + 1); j++) {
                System.out.print("*");
            }
            // Move to next row
            System.out.println();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        int N = 5;

        Solution.pattern9(N);
    }
}
