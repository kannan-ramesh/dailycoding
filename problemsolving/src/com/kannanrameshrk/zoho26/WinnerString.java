package com.kannanrameshrk.zoho26;

import java.util.Scanner;

public class WinnerString {

	public static void main(String[] args) {
//		Example:
//			Input: 123456
//			p1 = 123, p2 = 456
//
//			Sort each part in descending order:
//			p1 → 321
//			p2 → 654
//
//			Compare both:
//
//			Higher value wins
//
//			If both are same → Tie
		Scanner input=new Scanner(System.in);
		System.out.println("Enter String: ");
		String n=input.next();
		
		int t1=0;
		int t2=0;
		for(int i=n.length()-1;i>=0;i--) {
			if(i<3) {
				t1=(t1*10)+n.charAt(i)-'0';
			}else {
				t2=(t2*10)+n.charAt(i)-'0';
			}
		}
		System.out.println(t1+" --"+t2);
		if(t1>t2) {
			System.out.println("T1 is won..");
		}else if(t1<t2) {
			System.out.println("T2 is won..");
		}else {
			System.out.println("Match is tie..");
		}
	}
}
