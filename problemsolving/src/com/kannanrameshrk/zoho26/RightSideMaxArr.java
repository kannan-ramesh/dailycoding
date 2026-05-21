package com.kannanrameshrk.zoho26;

public class RightSideMaxArr {

	public static void main(String[] args) {
//		Example:
//			Input: 4,1,3,2,4,5,0
//
//			Output:
//			5,5,5,5,5,0,0
		int[] arr= {7,5,3};
		
		findans(arr);
		printArr(arr);
	}

	private static void printArr(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

	private static void findans(int[] arr) {
		
		for(int i=0;i<arr.length-1;i++) {
			int val=arr[i+1];
			for(int j=i+1;j<arr.length;j++) {
				if(val<arr[j]) {
					val=arr[j];
				}
			}
			arr[i]=val;
		}
		
	}

}
