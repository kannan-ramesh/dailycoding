package com.kannanrameshrk.zoho26;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) {
		int[] arr= {2,8,4,1,3};
		int target=6;
		
		Map<Integer,Integer> map=new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			int rem=target-arr[i];
			
			if(map.containsKey(rem)) {
				System.out.println("["+ map.get(rem)+","+i+"]");
				break;
			}
			map.put(arr[i],i);
		}

	}

}
