import java.io.*;
import java.util.* ;

public class Solution {
    public static int lengthOfLongestConsecutiveSequence(int[] arr, int N) {
        // Write your code here.
        if(arr==null||N==0){
            return 0;
        }
        Set<Integer>set=new HashSet<>();
        for(int i=0;i<N;i++){
            set.add(arr[i]);
        }
        int longest=0;
        for(int num:set){
            if(!set.contains(num-1)){
                int current=num;
                int streak=1;
                while(set.contains(current+1)){
                    current++;
                    streak++;
                }
                longest=Math.max(longest,streak);
            }
        }
        return longest;
    }
}
