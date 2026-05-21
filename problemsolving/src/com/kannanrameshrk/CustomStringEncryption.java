package com.kannanrameshrk;

import java.util.Scanner;

public class CustomStringEncryption {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("ENter String:");
		String s=input.next();
		
		
		encryptString(s);

	}

	private static void encryptString(String s) {
		int sum=0;
		String ans="";
		int len=s.length();
		
		for(int i=0;i<len;i++) {
			char c=s.charAt(i);
			if(Character.isDigit(c)) {
				int n=c-'0';
				sum+=n;
				ans+=9-n;
			}else {
				c=(char) (c+3);
				ans+=c;
			}
		}
		System.out.println(ans);
		int rotate=sum%len;
		
		String temp="";
		
		for(int i=rotate;i<len;i++) {
			temp+=ans.charAt(i);
		}
		for(int i=0;i<rotate;i++) {
			temp+=ans.charAt(i);
		}
		System.out.println(temp);
		reverse(temp);
	}

	private static void reverse(String temp) {
		String ans="";
		
		for(int i=temp.length()-1;i>=0;i--) {
			ans+=temp.charAt(i);
		}
		System.out.println(ans);
	}

}
