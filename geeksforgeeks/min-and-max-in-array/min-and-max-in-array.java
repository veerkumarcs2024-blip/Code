class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        Arrays.sort(arr);
        ArrayList<Integer> ne=new ArrayList<>();
        ne.add(arr[0]);
        ne.add(arr[arr.length-1]);
        
        return ne;
    }
}
