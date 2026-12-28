import java.io.*;
import java.util.* ;

import java.util.ArrayList;

public class Solution {
	public static ArrayList<ArrayList<Long>> printPascal(int n) {
		ArrayList<ArrayList<Long>> tr=new ArrayList<>();
		for(int i=0;i<n;i++){
			ArrayList<Long>row=new ArrayList<>(Collections.nCopies(i+1,1L));
			for(int j=1;j<i;j++){
				ArrayList<Long>pre=tr.get(i-1);
				long val=pre.get(j-1)+pre.get(j);
				row.set(j,val);
			}
			tr.add(row);
		}
		return tr;
	}
}
