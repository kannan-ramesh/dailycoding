package com.kannanrameshrk.zoho26;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HappyStrings {

	public static void main(String[] args) {
		int n=3,k=5;
		
		String ans=findString(n,k);
		System.out.println(ans);
	}

	private static String findString(int n, int k) {
		List<String> list=new ArrayList<>();
		list.add("a");
		list.add("b");
		list.add("c");
		
		while(list.get(0).length()<n) {
			List<String> temp=new ArrayList<>();
			
			for(String s:list) {
				if(s.startsWith("a")) {
					temp.add("b"+s);
					temp.add("c"+s);
				}else if(s.startsWith("b")) {
					temp.add("a"+s);
					temp.add("c"+s);
				}else {
					temp.add("a"+s);
					temp.add("b"+s);
				}
			}
			list=temp;
		}
		if(list.size()<k) {
			return "";
		}else {
			Collections.sort(list);
			return list.get(k-1);
		}
	}

}
