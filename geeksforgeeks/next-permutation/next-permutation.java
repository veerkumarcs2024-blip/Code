class Solution {
    void nextPermutation(int[] arr) {
        int n = arr.length;
        int pivot = -1;

        // 1. Find the rightmost index where arr[i] < arr[i + 1]
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) {
                pivot = i;
                break;
            }
        }

        // 2. If no pivot exists, reverse the entire array to get the lowest permutation
        if (pivot == -1) {
            reverse(arr, 0, n - 1);
            return;
        }

        // 3. Find the rightmost element strictly greater than arr[pivot]
        for (int j = n - 1; j > pivot; j--) {
            if (arr[j] > arr[pivot]) {
                swap(arr, pivot, j);
                break;
            }
        }

        // 4. Reverse the suffix after the pivot
        reverse(arr, pivot + 1, n - 1);
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private void reverse(int[] arr, int left, int right) {
        while (left < right) {
            swap(arr, left, right);
            left++;
            right--;
        }
    }
}