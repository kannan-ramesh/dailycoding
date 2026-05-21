package com.kannanrameshrk.pratice;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter number:");
		int n=input.nextInt();
		
		int ans=reverse(n);
		System.out.println(ans);
	}

	private static int reverse(int n) {
		int rev=0;
		
		while(n>0) {
			rev=rev*10+ n%10;
			n=n/10;
		}
		return rev;
	}

}
