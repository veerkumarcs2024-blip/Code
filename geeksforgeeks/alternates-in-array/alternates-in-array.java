class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {
        ArrayList<Integer>re=new ArrayList<>();
        for(int i=0;i<arr.length;i+=2){
            re.add(arr[i]);
        }
        return re;
    }
}