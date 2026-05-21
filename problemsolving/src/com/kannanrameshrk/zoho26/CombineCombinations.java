package com.kannanrameshrk.zoho26;

import java.util.ArrayList;
import java.util.List;

public class CombineCombinations {

	public static void main(String[] args) {
		int n=4,k=3;
		List<List<Integer>> res=new ArrayList<>();
		combine(1,n,k,res,new ArrayList<Integer>());
		System.out.println(res);
	}

	private static void combine(int start, int n, int k, List<List<Integer>> res, ArrayList<Integer> cur) {
		if(cur.size()==k) {
			res.add(new ArrayList<Integer>(cur));
			return;
		}
		
		for(int i=start;i<=n;i++) {
			cur.add(i);
			combine(i+1,n,k,res,cur);
			cur.remove(cur.size()-1);
		}
		
	}

}
