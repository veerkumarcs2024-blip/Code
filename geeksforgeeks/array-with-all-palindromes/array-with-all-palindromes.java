class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.
        if(arr==null){
            return false;
        }
        for(int num:arr){
            if(!isPalindrome(num)){
                return false;
            }
        }
        return true;
    }
    private static boolean isPalindrome(int num){
        if(num<0){
            return false;
        }
        int original =num;
        int reverse=0;
        
        while(num>0){
            int digit=num%10;
            reverse=reverse*10+digit;
            num/=10;
        }
        return original==reverse;
    }
}