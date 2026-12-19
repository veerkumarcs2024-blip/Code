class Solution {
    public int missingNumber(int[] arr) {
        // code here
        int n=arr.length;
        for(int i=0;i<n;i++){
            while(arr[i]>=1 &&arr[i]<=n&&arr[arr[i]-1]!=arr[i]){
                int correctIdx=arr[i]-1;
                int temp=arr[i];
                arr[i]=arr[correctIdx];
                arr[correctIdx]=temp;
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]!=i+1){
                return i+1;
            }
        }
        return n+1;
    }
}
