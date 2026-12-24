class Solution {
    public String minSum(int[] arr) {
        // code here
        int[] freq=new int[10];
        for(int d:arr){
            freq[d]++;
        }
        StringBuilder num1=new StringBuilder();
        StringBuilder num2=new StringBuilder();
        boolean turn=true;
        for(int d=0;d<=9;d++){
            while(freq[d]-->0){
                if(turn){
                    num1.append(d);
                }else{
                    num2.append(d);
                }
                turn=!turn;
            }
        }
        int i=num1.length()-1;
        int j=num2.length()-1;
        int carry=0;
        StringBuilder sum=new StringBuilder();
        while(i>=0||j>=0||carry>0){
            int d1=(i>=0)?num1.charAt(i--)-'0':0;
            int d2=(j>=0)?num2.charAt(j--)-'0':0;
            int total=d1+d2+carry;
            sum.append(total%10);
            carry=total/10;
        }
        sum.reverse();
        int idx=0;
        while(idx<sum.length()-1&&sum.charAt(idx)=='0'){
            idx++;
        }
        return sum.substring(idx);
    }
}
