class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>>result=new ArrayList<>();
        backtrack(candidates,0,target,new ArrayList<>(),result);
        return result;
    }
        private void backtrack(
            int[] candidates,
            int index,
            int remaining,
            List<Integer>current,
            List<List<Integer>>result){
                if(remaining==0){
                    result.add(new ArrayList<>(current));
                    return;
                }
                for(int i=index;i<candidates.length;i++){
                    int candidate=candidates[i];
                    if(candidate>remaining){
                        break;
                    }
                    current.add(candidate);
                    backtrack(candidates,i,remaining-candidate,current,result);
                    current.remove(current.size()-1);
                }
            }
}