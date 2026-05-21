package com.kannanrameshrk.zoho26;

import java.util.Arrays;

public class InterSectionOfArray {

	public static void main(String[] args) {
		int[] arr1= {1,2,2,1,3,2};
		int[] arr2= {2,2,2};
		
		find(arr1,arr2);

	}

	private static void find(int[] arr1, int[] arr2) {
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		int i = 0,j=0,k=0;
		int[] res=new int[Math.min(arr1.length, arr2.length)];
		
		while(i<arr1.length && j<arr2.length) {
			if(arr1[i]==arr2[j]) {
				res[k++]=arr1[i];
				i++;
				j++;
			}else if(arr1[i]<arr2[j]) {
				i++;
			}else {
				j++;
			}
		}
		
		for(int v:res) {
			System.out.print(v+",");
		}
	}

}
