package com.kannanrameshrk.zoho26;

import java.util.Arrays;

public class PlusOne {

	public static void main(String[] args) {
		int[] arr= {1,0,0,9};
		
		int[] ans=plusOnes(arr);
		System.out.println(Arrays.toString(ans));
	}

	private static int[] plusOnes(int[] arr) {
		for(int i=arr.length-1;i>=0;i--) {
			arr[i]+=1;
			
			if(arr[i]<10) {
				return arr;
			}else {
				arr[i]=0;
			}
		}
		arr=new int[arr.length+1];
		arr[0]=1;
		return arr;
	}

}
