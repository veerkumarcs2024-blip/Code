class Solution {
    public int kthSmallest(int[] arr, int k) {
        // Code here
        // Arrays.sort(arr);
        // return arr[k-1];
        PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:arr){
            maxHeap.offer(num);
            if(maxHeap.size()>k){
                maxHeap.poll();
            }
        }
        return maxHeap.peek();
    }
}
