package com.kannanrameshrk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutationsum2 {

	public static void main(String[] args) {
		int[] candidates = {10,1,2,7,6,1,5};
		int target = 8;
				// Output: 
//				 [
//				 [1,1,6],
//				 [1,2,5],
//				 [1,7],
//				 [2,6]
//				 ]
		
		List<List<Integer>> ans=new ArrayList<>();
		List<Integer> list=new ArrayList<>();
		Arrays.sort(candidates);
		solve(candidates,target,0,0,ans,list);
		System.out.println(ans);
	}

	private static void solve(int[] arr, int target, int i, int sum, List<List<Integer>> ans, List<Integer> list) {
		if(sum==target) {
			ans.add(new ArrayList<>(list));
			return;
		}
		
		if(sum>target) {
			return;
		}
		int prev=-1;
		for(int j=i;j<arr.length-1;j++) {
			if(prev==arr[j]) {
				continue;
			}
			list.add(arr[j]);
			solve(arr,target,j+1,sum+arr[j],ans,list);
			list.remove(list.size()-1);
			prev=arr[j];
		}
		
	}

}
