import java.io.*;
import java.util.* ;

public class Solution {
    public static int modularExponentiation(int x, int n, int m) {
        // Write your code here. 
        long ans=1L % m;
        long base=x % m;
        long exp=n;
        while(exp>0){
            if((exp&1L)==1L){
                ans=(ans*base)%m;
            }
            base=(base*base)%m;
            exp>>=1;
        }
        return (int)ans;
    }
}
