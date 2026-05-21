package com.kannanrameshrk.pratice;

import java.util.Scanner;

public class CountVowelsandConsonants {

	public static void main(String[] args) {
		Scanner  input=new Scanner(System.in);
		System.out.println("ENter String:");
		String str=input.next();
		
		countvowelsConsonants(str);

	}

	private static void countvowelsConsonants(String str) {
		int vowels=0,consonants=0;
		
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			
			if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
				vowels++;
			}else {
				consonants++;
			}
		}
		System.out.println("vowels = "+ vowels +", Consonants = "+consonants);
	}

}
