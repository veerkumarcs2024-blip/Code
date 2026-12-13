class Solution {
    public int maxCircularSum(int arr[]) {
        // code here
        int totalSum=0;
        int currMax=0;
        int maxNormal=Integer.MIN_VALUE;
        int currMin=0;
        int minSubarray=Integer.MAX_VALUE;
        for(int num:arr){
            totalSum+=num;
            currMax=Math.max(num,currMax+num);
            maxNormal=Math.max(maxNormal,currMax);
            currMin=Math.min(num,currMin+num);
            minSubarray=Math.min(minSubarray,currMin);
        }
        if(maxNormal<0){
            return maxNormal;
        }
        int maxCircular=totalSum-minSubarray;
        return Math.max(maxNormal,maxCircular);
    }
}
