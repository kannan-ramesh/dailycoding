package com.kannanrameshrk.zoho26;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

	public static void main(String[] args) {
		String[] strs = {"eat","tea","tan","ate","nat","bat"};

		//Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
		Map<String,List<String>> map=new HashMap<>();
		
		for(int i=0;i<strs.length;i++) {
			String s=strs[i];
			char[] c=s.toCharArray();
			Arrays.sort(c);
			String st=new String(c);
			
			if(map.containsKey(st)) {
				map.get(st).add(s);
			}else {
				map.put(st, new ArrayList<>());
				map.get(st).add(s);
			}
		}
		System.out.println(map);
	}

}
