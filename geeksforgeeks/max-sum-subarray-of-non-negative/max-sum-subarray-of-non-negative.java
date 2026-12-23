class Solution {
    public ArrayList<Integer> findSubarray(int arr[]) {
        // code here
        long currSum=0;
        long maxSum=-1;
        int currStart=0;
        int bestStart=-1;
        int bestEnd=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>=0){
                if(currSum==0 && i>0 && arr[i-1]<0){
                    currStart=i;
                }
                currSum+=arr[i];
                int currLen=i-currStart+1;
                int bestLen=(bestStart==-1)?0:(bestEnd-bestStart+1);
                if(currSum>maxSum||(currSum==maxSum&&currLen>bestLen)){
                    maxSum=currSum;
                    bestStart=currStart;
                    bestEnd=i;
                }
            }else{
                currSum=0;
                currStart=i+1;
            }
        }
        ArrayList<Integer>result=new ArrayList<>();
        if(bestStart==-1){
            result.add(-1);
            return result;
        }
        for(int i=bestStart;i<=bestEnd;i++){
            result.add(arr[i]);
        }
        return result;
    }
}