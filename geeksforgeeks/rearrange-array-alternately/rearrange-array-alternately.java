class Solution {
    public void rearrange(int arr[]) {
        // code here
        int n=arr.length;
        if(n<=1) return;
        Arrays.sort(arr);
        int m=n/2;
        int[] left=Arrays.copyOfRange(arr,0,m);
        int[] right=Arrays.copyOfRange(arr,m,n);
        
        int idx=0;
        int l=0;
        int r=right.length-1;
        while(l<left.length&&r>=0){
            arr[idx++]=right[r--];
            arr[idx++]=left[l++];
        }
        while(r>=0){
            arr[idx]=right[r--];
        }
        while(l<left.length){
            arr[idx]=left[l++];
        }
    }
}
