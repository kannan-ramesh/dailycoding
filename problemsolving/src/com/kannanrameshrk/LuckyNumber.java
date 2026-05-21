package com.kannanrameshrk;

public class LuckyNumber {

	public static void main(String[] args) {
		//int[] arr= {1,2,2,3};
		int[] arr= {5,5,5,5};
		
		int[] freq=new int[500];
		
		for(int i=0;i<arr.length;i++) {
			freq[arr[i]]++;
		}
		
		int max=0;
		
		for(int i=0;i<freq.length;i++) {
			if(freq[i]==i) {
				max=Math.max(max, i);
			}
		}
		
		if(max==0) {
			max=-1;
		}
		System.out.println(max);
	}

}
