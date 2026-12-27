import java.io.*;
import java.util.* ;

public class Solution {
	public static int findMajority(int[] arr, int n) {
		// Write your code here.
		int candidate=0;
		int count=0;
		for(int i=0;i<n;i++){
			if(count==0){
				candidate=arr[i];
				count=1;
			}else if(arr[i]==candidate){
				count++;
			}else{
				count--;
			}
		}
		int freq=0;
		for(int i=0;i<n;i++){
			if(arr[i]==candidate){
				freq++;
			}
		}
		return freq>n/2?candidate:-1;
	}
}
