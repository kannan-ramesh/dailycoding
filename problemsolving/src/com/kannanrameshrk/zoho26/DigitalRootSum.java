package com.kannanrameshrk.zoho26;

import java.util.Scanner;

public class DigitalRootSum {

	public static void main(String[] args) {
//		Given a number, repeatedly sum its digits until it becomes a single digit.
//
//		Example:
//		198 → 1+9+8 = 18 → 1+8 = 9
		Scanner input=new Scanner(System.in);
		System.out.println("Enter Number:");
		int n=input.nextInt();
		System.out.println("Root sum is: "+findSum(n));

	}

	private static int findSum(int n) {
		int sum=0;
		while(n>0) {
			sum+=n%10;
			n/=10;
		}
		return sum>=10?findSum(sum):sum;
	}

}
