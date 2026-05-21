package com.kannanrameshrk.pratice;

public class AnagramCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Input: "listen" and "silent"
//		Output: Anagram
//		Input: "hello" and "world"
//		Output: Not Anagram
		String str1="hello",str2="world";
		
		if(checkAnagaram(str1,str2)) {
			System.out.println("The string is anagram..");
		}else {
			System.out.println("The String is Not a Anagram");
		}

	}

	private static boolean checkAnagaram(String str1, String str2) {
		char[] fre=new char[26];
		
		for(int i=0;i<str1.length();i++) {
			fre[str1.charAt(i)-'a']++;
		}
		for(int i=0;i<str2.length();i++) {
			fre[str2.charAt(i)-'a']--;
		}
		
		for(int i=0;i<fre.length;i++) {
			if(fre[i]!=0) return false;
		}
		return true;
	}
}