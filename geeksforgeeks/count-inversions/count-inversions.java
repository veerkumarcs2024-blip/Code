class Solution {
    public int inversionCount(int arr[]) {
        // code here
        if(arr==null||arr.length<2){
            return 0;
        }
        int[]temp=new int[arr.length];
        return(int)mergeSortAndCount(arr,temp,0,arr.length-1);
    }
    private static long mergeSortAndCount(int[]arr,int[]temp,int left,int right){
        if(left>=right){
            return 0L;
        }
        int mid=left+(right-left)/2;
        long count=0L;
        count+=mergeSortAndCount(arr,temp,left,mid);
        count+=mergeSortAndCount(arr,temp,mid+1,right);
        count+=mergeAndCount(arr,temp,left,mid,right);
        return count;
    }
    private static long mergeAndCount(int[]arr,int[]temp,int left,int mid,int right){
        int i=left;
        int j=mid+1;
        int k=left;
        long inversions=0L;
        while(i<=mid&&j<=right){
            if(arr[i]<=arr[j]){
                temp[k++]=arr[i++];
            }else{
                temp[k++]=arr[j++];
                inversions+=(mid-i+1);
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while(j<=right){
            temp[k++]=arr[j++];
        }
        for(int idx=left;idx<=right;idx++){
            arr[idx]=temp[idx];
        }
        return inversions;
    }
}