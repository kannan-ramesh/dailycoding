package com.kannanrameshrk.pratice;

import java.util.Scanner;

public class CheckPalindromeString {

	public static void main(String[] args) {
//		Input: "racecar"
//			Output: Palindrome
//			Input: "A man a plan a canal Panama"
//			Output: Palindrome (ignore spaces/case)
//			Input: "hello"
//			Output: Not Palindrome
		Scanner input=new Scanner(System.in);
		System.out.println("Enter String:");
		String str=input.nextLine();
		
		if(checkPalindrome(str)){
			System.out.println("Palindrome..");
		}else {
			System.out.println("Not a Palindrome..");
		}

	}

	private static boolean checkPalindrome(String str) {
		int start=0,end=str.length()-1;
		str=str.toUpperCase();
		
		while(start<=end) {
			if(str.charAt(end)==' ') {
				end--;;
			}else if(str.charAt(start)==' ') {
				start++;
			}else if(str.charAt(end)!=str.charAt(start)) {
				return false;
			}else {
				start++;
				end--;
			}
		}
		return true;
	}

}
