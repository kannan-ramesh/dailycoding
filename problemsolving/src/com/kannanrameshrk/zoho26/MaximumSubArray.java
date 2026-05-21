package com.kannanrameshrk.zoho26;

public class MaximumSubArray {

	public static void main(String[] args) {
		int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
		//Output: 6
		
		int sum=nums[0];
		int maxSum=nums[0];
		int start=0;
		int end=0;
		int tempStart=0;
		
		for(int i=1;i<nums.length;i++) {
			if(nums[i]>sum+nums[i]) {
				tempStart=i;
				sum=nums[i];
			}else {
				sum=sum+nums[i];
			}
			
			if(maxSum<sum) {
				maxSum=sum;
				start=tempStart;
				end=i;
			}
		}
		System.out.println(maxSum);
		for(int i=start;i<=end;i++) {
			System.out.print(nums[i]+",");
		}
	}

}
