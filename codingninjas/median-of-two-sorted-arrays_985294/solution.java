public class Solution {
    public static double median(int[] a, int[] b) {
    	// Write your code here.
        if (a.length > b.length) {
            return median(b, a);
        }

        int n = a.length;
        int m = b.length;
        int total = n + m;
        int leftSize = (total + 1) / 2;

        int low = 0;
        int high = n;

        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = leftSize - i;

            int aLeft = (i == 0) ? Integer.MIN_VALUE : a[i - 1];
            int aRight = (i == n) ? Integer.MAX_VALUE : a[i];
            int bLeft = (j == 0) ? Integer.MIN_VALUE : b[j - 1];
            int bRight = (j == m) ? Integer.MAX_VALUE : b[j];

            if (aLeft <= bRight && bLeft <= aRight) {
                int maxLeft = Math.max(aLeft, bLeft);
                if (total % 2 == 1) {
                    return maxLeft;
                }
                int minRight = Math.min(aRight, bRight);
                return (maxLeft + minRight) / 2.0;
            } else if (aLeft > bRight) {
                high = i - 1;
            } else {
                low = i + 1;
            }
        }

        return 0.0;
    }
}
