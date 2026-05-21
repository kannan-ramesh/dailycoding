package com.kannanrameshrk.zoho26;

import java.util.HashSet;
import java.util.Set;

public class ContainDuplicates {

	public static void main(String[] args) {
		int[] arr= {1,3,7,2,3,8};
		
		System.out.println(findDup(arr,arr.length));

	}

	private static boolean findDup(int[] arr, int n) {
		Set<Integer> set=new HashSet<>();
		
		for(int i:arr) {
			if(!set.add(i)) {
				return true;
			}
		}
		return false;
	}

}
