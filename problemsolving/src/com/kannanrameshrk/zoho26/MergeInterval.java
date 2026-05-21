package com.kannanrameshrk.zoho26;

import java.util.Arrays;
import java.util.Stack;

public class MergeInterval {

	public static void main(String[] args) {
		int[][] intervals = {{4,7},{1,4}};
		//Output: [[1,6],[8,10],[15,18]]
		Arrays.sort(intervals,(a,b)-> a[0]-b[0]);
		Stack<int []> stack=new Stack<>();
		
		for(int[] i:intervals) {
			if(stack.isEmpty() || stack.peek()[1]<i[0]) {
				stack.push(i);
			}else {
				int[] arr=stack.pop();
				arr[1]=Math.max(arr[1], i[1]);
				stack.push(arr);
			}
		}
		for(int[] i:stack) {
			System.out.println(i[0]+","+i[1]);
		}
	}

}
