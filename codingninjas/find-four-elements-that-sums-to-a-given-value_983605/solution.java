import java.io.*;
import java.util.* ;

public class Solution {
  public static String fourSum(int[] arr, int target, int n) {
      // Write your code here.
      if(arr==null||n<4){
        return "No";
      }
      Arrays.sort(arr);
      long targetLong=target;
      for(int i=0;i<n-3;i++){
        for(int j=i+1;j<n-2;j++){
          int left=j+1;
          int right=n-1;
          while(left<right){
            long sum=arr[i]+arr[j]+arr[left]+arr[right];
            if(sum==targetLong){
              return "Yes";
            }else if(sum<targetLong){
              left++;
            }else{
              right--;
            }
          }
        }
      }
     return "No";
  }
}
