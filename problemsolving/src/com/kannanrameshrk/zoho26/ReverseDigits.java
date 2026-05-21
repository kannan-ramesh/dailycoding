package com.kannanrameshrk.zoho26;

import java.util.Scanner;

public class ReverseDigits {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter digits:");
		int n=input.nextInt();
		
		System.out.println(reverseDigit(n));

	}

	private static int reverseDigit(int n) {
		int res=0;
		
		for(int i=1;i<=32;i++) {
			res+=(n&1);
			n=n>>1;
			if(i<=31) {
				res=res<<1;
			}
		}
		return res;
	}

}
