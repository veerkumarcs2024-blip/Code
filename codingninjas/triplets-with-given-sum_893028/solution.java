import java.util.* ;
import java.io.*; 
public class Solution {

	public static ArrayList<ArrayList<Integer>> findTriplets(int[] arr, int n, int K)  {

	    // Write your code here.
		ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
		Arrays.sort(arr);
		for(int i=0;i<n-2;i++){
			if(i>0&&arr[i]==arr[i-1]){
				continue;
			}
			int left=i+1;
			int right=n-1;
			long target=(long)K-arr[i];
			while(left<right){
				long sum=(long)arr[left]+arr[right];
				if(sum==target){
					ArrayList<Integer>tri=new ArrayList<>(3);
					tri.add(arr[i]);
					tri.add(arr[left]);
					tri.add(arr[right]);
					ans.add(tri);
					left++;
					right--;
					while(left<right&&arr[left]==arr[left-1]){
						left++;
					}
					while(left<right&&arr[right]==arr[right+1]){
						right--;
					}
				}else if(sum<target){
					left++;
				}else{
					right--;
				}
			}
		}
		return ans;
	}
}
