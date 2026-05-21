package com.kannanrameshrk;

import java.util.Arrays;

public class SortArrayFreq {

	public static void main(String[] args) {
		
		int[] arr = {6,4,7,13,4,6,4,4,13,4,6};
		
		findFreq(arr);
	}

	private static void findFreq(int[] arr) {
		
		int max=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			max=Math.max(max, arr[i]);
		}
		
		int[][] freq=new int[max+1][2];
		
		for(int i=0;i<arr.length;i++) {
			freq[arr[i]][1]++;
			freq[arr[i]][0]=arr[i];
		}
		
		for (int i = 0; i < freq.length - 1; i++) {
		    for (int j = i + 1; j < freq.length; j++) {
		        
		        // sort by frequency DESC
		        if (freq[i][1] < freq[j][1]) {

		            int tempVal = freq[i][0];
		            int tempFreq = freq[i][1];

		            freq[i][0] = freq[j][0];
		            freq[i][1] = freq[j][1];

		            freq[j][0] = tempVal;
		            freq[j][1] = tempFreq;
		        }
		    }
		}
		
		for(int i=0;i<freq.length;i++) {
			if(freq[i][1]==0) {
				break;
			}
			int run=freq[i][1];
			int k=0;
			while(k<run) {
				System.out.print(freq[i][0]+",");
				k++;
			}
		}
		//System.out.println(Arrays.deepToString(freq));
	}
}