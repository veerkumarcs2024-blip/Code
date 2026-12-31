import java.util.*;
import java.io.*;
import java.util.ArrayList;

public class Solution {
    public static int[] missingAndRepeating(ArrayList<Integer> arr, int n) {
        long N = n;

        // Expected sum and sum of squares for 1..N
        long expectedSum = N * (N + 1) / 2;
        long expectedSqSum = N * (N + 1) * (2 * N + 1) / 6;

        // Actual sum and sum of squares from arr
        long actualSum = 0;
        long actualSqSum = 0;
        for (int i = 0; i < n; i++) {
            long val = arr.get(i);
            actualSum += val;
            actualSqSum += val * val;
        }

        // diff1 = R - M
        // diff2 = R^2 - M^2 = (R - M)(R + M)
        long diff1 = actualSum - expectedSum;
        long diff2 = actualSqSum - expectedSqSum;
        long sumRM = diff2 / diff1; // R + M

        int repeating = (int) ((diff1 + sumRM) / 2);
        int missing = (int) (repeating - diff1);

        // Return {missing, repeating} as required by the problem statement
        return new int[]{missing, repeating};
    }
}
