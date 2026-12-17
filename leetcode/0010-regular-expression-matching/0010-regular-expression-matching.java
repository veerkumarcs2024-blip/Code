class Solution {
    public boolean isMatch(String s, String p) {
        int m=s.length();
        int n=p.length();
        boolean[][]db=new boolean[m+1][n+1];
        db[0][0]=true;
        for(int j=2;j<=n;j++){
            if(p.charAt(j-1)=='*'){
                db[0][j]=db[0][j-2];
            }
        }
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                char pChar=p.charAt(j-1);
                if(pChar=='*'){
                    db[i][j]=db[i][j-2];
                    char pre=p.charAt(j-2);
                    if(pre=='.'||pre==s.charAt(i-1)){
                        db[i][j]=db[i][j]||db[i-1][j];
                    }
                }else if(pChar=='.'||pChar==s.charAt(i-1)){
                    db[i][j]=db[i-1][j-1];
                }
            }
        }
        return db[m][n];
    }
}