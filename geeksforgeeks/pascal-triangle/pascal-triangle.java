class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer> no=new ArrayList<>();
        long val=1;
        no.add((int)val);
        for(int k=1;k<n;k++){
            val=val*(n-k)/k;
            no.add((int)val);
        }
        return no;
    }
}