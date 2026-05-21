package com.kannanrameshrk.pratice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrimeNumbers {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter number:");
		int n=input.nextInt();
		
		findPrime(n);

	}

	private static void findPrime(int n) {
		List<Integer> arr=new ArrayList<>();
		
		for(int i=2;i<=n;i++) {
			boolean isPrime=true;
			
			for(int j=2;j*j<=i;j++) {
				if(i%j==0) {
					isPrime=false;
				}
			}
			if(isPrime) {
				arr.add(i);
			}
		}
		System.out.println(arr);
	}

}
