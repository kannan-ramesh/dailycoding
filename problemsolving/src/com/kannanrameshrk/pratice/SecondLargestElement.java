package com.kannanrameshrk.pratice;

public class SecondLargestElement {

	public static void main(String[] args) {
		int[] arr= {12, 35,1,10,34,1,98,98};
		int n=arr.length;
		
		System.out.println(findSecondMax(arr,n));

	}

	private static int findSecondMax(int[] arr, int n) {
		int max1=Integer.MIN_VALUE;
		int max2=max1;
		
		for(int i=0;i<n;i++) {
			if(arr[i]>max1) {
				max2=max1;
				max1=arr[i];
			}else if(arr[i]>max2 && arr[i] != max1) {
				max2=arr[i];
			}
		}
		return max2;
	}

}
