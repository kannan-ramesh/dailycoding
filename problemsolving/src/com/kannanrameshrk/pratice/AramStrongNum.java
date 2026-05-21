package com.kannanrameshrk.pratice;

import java.util.Scanner;

public class AramStrongNum {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("ENter number:");
		int num=input.nextInt();
		
		if(check(num)) {
			System.out.println("Armstrong Number...");
		}else {
			System.out.println("No a Armstrong Number...");
		}

	}

	private static boolean check(int num) {
		int digits = String.valueOf(num).length();
		int ans=0;
		int val=num;
		
		while(num>0) {
			int temp=num%10;
			ans+=mul(temp,digits);
			num=num/10;
		}
		return val==ans;
	}

	private static int mul(int temp, int digits) {
		int total=1;
		
		while(digits>0) {
			total*=temp;
			digits--;
		}
		return total;
	}

}
