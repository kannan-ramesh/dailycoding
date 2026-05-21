package com.kannanrameshrk.zoho26;

public class RemoveDupSortArray {

	public static void main(String[] args) {
		int[] arr= {1,1,1,2,2,3,4,5,5,5,5,6};
		int n=arr.length;
		
		if(n<=2) {
			System.out.println(n);
			return;
		}
		int left=2;
		for(int right=2;right<n;right++) {
			if(arr[right]!=arr[left-2]) {
				arr[left]=arr[right];
				left++;
			}
		}
		System.out.println(left);
		for(int i=0;i<left;i++) {
			System.out.print(arr[i]+",");
		}
	}

}
