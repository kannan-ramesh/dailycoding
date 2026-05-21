package com.kannanrameshrk.zoho26;

import java.util.Arrays;

public class SqureOfSortArray {

	public static void main(String[] args) {
		int[] arr= {-4,-1,0,3,10};
		
		int start=0;
		int end=arr.length-1;
		int index=arr.length-1;
		int result[]=new int[arr.length];
		
		while(start<=end) {
			int leftSq = arr[start]*arr[start];
			int rightSq = arr[end]*arr[end];
			
			if(leftSq>rightSq) {
				result[index]=leftSq;
				start++;
			}else {
				result[index]=rightSq;
				end--;
			}
			index--;
		}
		System.out.println(Arrays.toString(result));
	}

}
