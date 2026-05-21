package com.kannanrameshrk.zoho26;

public class BusSellStock {

	public static void main(String[] args) {
		int[] arr= {7,5,5,3,6,4};
		int profit=0;
		int min=Integer.MAX_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}else {
				int price=arr[i]-min;
				profit=Math.max(profit, price);
			}
		}
		System.out.println(profit);

	}

}
