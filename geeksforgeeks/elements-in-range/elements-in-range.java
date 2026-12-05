class Solution {
    public boolean checkElements(int start, int end, int[] arr) {
        // code here
        Set<Integer>seen=new HashSet<>();
        for(int num:arr){
            seen.add(num);
        }
        for(int target=start; target<=end; target++){
            if(!seen.contains(target)){
                return false;
            }
        }
        return true;
    }
}