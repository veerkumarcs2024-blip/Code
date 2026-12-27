class Solution {
    public int rowWithMax1s(int[][] arr) {
        // code here
        int rows=arr.length;
        int cols=arr[0].length;
        int col=cols-1;
        int bestRow=-1;
        for(int row=0;row<rows;row++){
            while(col>=0&&arr[row][col]==1){
                bestRow=row;
                col--;
                
            }
        }
        return bestRow;
    }
};