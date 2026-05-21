package com.kannanrameshrk.pratice;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		//Input: strs = ["flower","flow","flight"]
			//	Output: "fl"
		String[] str = {"fleower","leow","fleight"};
		System.out.println(	findString(str));
	}

	private static String findString(String[] str) {
		String res="";
		String s=str[0];
		
		for(int i=0;i<s.length();i++) {
			char c=s.charAt(i);
			
			for(int j=1;j<str.length;j++) {
				if(i>= str[j].length() || str[j].charAt(i)!=c) {
					return res;
				}
			}
			res+=c;
		}
		return res;
	}

}
