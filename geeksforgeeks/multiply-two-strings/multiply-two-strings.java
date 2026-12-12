class Solution {
    public String multiplyStrings(String s1, String s2) {
        if(s1==null || s2==null || s1.isEmpty() || s2.isEmpty()){
            return "0";
        }
        // code here
        boolean ne1=s1.charAt(0)=='-';
        boolean ne2=s2.charAt(0)=='-';
        boolean isNegative=ne1^ne2;
        int start1=ne1 ? 1:0;
        int start2=ne2 ? 1:0;
        int n=s1.length()-start1;
        int m=s2.length()-start2;
        if(n==0 || m==0){
            return "0";
        }
        int[] res=new int [n + m];
        for(int i=n-1;i>=0;i--){
            int d1=s1.charAt(start1 + i)-'0';
            for(int j=m-1;j>=0;j--){
                int d2=s2.charAt(start2 + j)-'0';
                int sum=d1*d2+res[i+j+1];
                res[i+j+1]=sum%10;
                res[i+j]+=sum/10;
            }
        }
        int idx=0;
        while(idx<res.length && res[idx]==0){
            idx++;
        }
        if(idx==res.length){
            return "0";
        }
        StringBuilder sb=new StringBuilder();
        if(isNegative){
            sb.append('-');
        }
        while(idx<res.length){
            sb.append(res[idx]);
            idx++;
        }
        return sb.toString();
    }
}