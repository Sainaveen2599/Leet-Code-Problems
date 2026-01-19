public class PowerOf2 {
    /*
 * Problem: Power of Two
 * ------------------------------------
 * Given an integer n, return true if it is a power of two.
 * Otherwise, return false.
 *
 * Approach:
 * - If n <= 0, it cannot be a power of two.
 * - Repeatedly divide n by 2 while it is even.
 * - If the final value becomes 1, it is a power of two.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

    // Method to check if a number is power of two
    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 2 == 0) {
            n /= 2;
        }

        return n == 1;
    }

    // Main method for testing
    public static void main(String[] args) {

        int[] testCases = {1, 2, 3, 4, 8, 16, 18, 0, -2};

        for (int n : testCases) {
            System.out.println("n = " + n + " → " + isPowerOfTwo(n));
        }
    }
}

