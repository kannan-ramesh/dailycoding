package com.kannanrameshrk;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDupChar {

	public static void main(String[] args) {
//		Remove duplicates from the given string. For characters, keep the first occurrence, and for numbers, keep the last occurrence.
//		Do not use additional variables to store the values.
//
//		Input: a1b2c34c3b2cb3a1d
//
//		Output: abc4231d
		String s="a1b2c34c3b2cb3a1d";
		
		Set<Character> set=new LinkedHashSet<>();
		
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			if(set.contains(c) && Character.isDigit(c)) {
				set.remove(c);
			}
			set.add(c);
			
		}
		System.out.println(set.toString());
	}

}
