import java.util.* ;
import java.io.*; 
public class Solution {
	public static int uniquePaths(int m, int n) {
		// Write your code hereint 
		int totalStep=m+n-2;
		int r=Math.min(m-1,n-1);
		long result=1;
		for(int i=1;i<=r;i++){
			result=result*(totalStep-r+i)/i;
		}
		return (int)result;
	}
}
