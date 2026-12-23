import java.util.ArrayList;

public class Solution {
    public static int getMedian(ArrayList<ArrayList<Integer>> matrix) {
        int n = matrix.size();
        int m = matrix.get(0).size();

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            low = Math.min(low, matrix.get(i).get(0));
            high = Math.max(high, matrix.get(i).get(m - 1));
        }

        int desired = (n * m + 1) / 2;

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = 0;

            for (int i = 0; i < n; i++) {
                count += countLessOrEqual(matrix.get(i), mid);
            }

            if (count < desired) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    // Number of elements in a sorted row <= target (upper bound)
    private static int countLessOrEqual(ArrayList<Integer> row, int target) {
        int left = 0;
        int right = row.size();

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (row.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}
