class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        if(k<=0)return false;
        java.util.Set<Integer>wi=new java.util.HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(wi.contains(nums[i])){
                return true;
            }
            wi.add(nums[i]);
            if(wi.size()>k){
                wi.remove(nums[i-k]);
            }
        }
        return false;
    }
}