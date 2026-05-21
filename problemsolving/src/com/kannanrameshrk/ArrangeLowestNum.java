package com.kannanrameshrk;

import java.util.Arrays;

public class ArrangeLowestNum {

	public static void main(String[] args) {
		int arr[]= {3,10,30,110,34,6,1};
		
		String[] nums=new String[arr.length];
		
		for(int i=0;i<arr.length;i++) {
			nums[i]=arr[i]+"";
		}
		
		Arrays.sort(nums,(a,b)->(a+b).compareTo(b+a));
		
		String ans="";
		
		for(String s:nums) {
			ans=ans+s;
		}
		System.out.println(Long.valueOf(ans));
	}

}
