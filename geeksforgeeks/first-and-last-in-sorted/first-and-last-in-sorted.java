class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> result=new ArrayList<>();
        int first=findBound(arr,x,true);
        if(first==-1){
            result.add(-1);
            result.add(-1);
            return result;
        }
        int last=findBound(arr,x,false);
        result.add(first);
        result.add(last);
        return result;
    }
    private int findBound(int[]arr,int x,boolean findFirst){
        int low=0;
        int high=arr.length-1;
        int bound=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==x){
                bound=mid;
                if(findFirst){
                    high=mid-1;
                }else{
                    low=mid+1;
                }
            }else if(arr[mid]>x){
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return bound;
    }
}
