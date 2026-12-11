class Solution {
    int maxValue(int arr[]) {
        // Complete the function
        if( arr==null || arr.length==0) {
            return 0;
        }
        Arrays.sort(arr);
        long mod=1_000_000_007L;
        long sum=0;
        for(int i=0;i<arr.length;i++){
            long term=((long)arr[i]*i)%mod;
            sum=(sum+term)%mod;
        }
        return (int) sum;
    }
}
