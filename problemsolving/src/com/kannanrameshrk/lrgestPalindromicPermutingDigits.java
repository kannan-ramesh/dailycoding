package com.kannanrameshrk;

public class lrgestPalindromicPermutingDigits {

	public static void main(String[] args) {
		String s = "313551";
        String res = largestPalindrome(s);
        System.out.println(res);
		
		
	}

	private static String largestPalindrome(String s) {
		int n=s.length();
		
		int[] freq=new int[10];
		
		for(int i=0;i<n;i++) {
			freq[s.charAt(i)-'0']++;
		}
		
		if(!possibility(freq)) {
			return "";
		}
		
		int[] largest=new int[n];
		int front=0;
		
		for(int i=9;i>=0;i--) {
			if(freq[i]%2!=0) {
				largest[n/2]=i;
				freq[i]--;
			}
			
			while(freq[i]>0) {
				largest[front]=i;
				largest[n-front-1]=i;
				freq[i]-=2;
				front++;
			}
		}
		
		StringBuilder res=new StringBuilder();
		
		for(int i=0;i<largest.length;i++) {
			res.append((char)('0'+largest[i]));
		}
		return res.toString();
	}

	private static boolean possibility(int[] freq) {
		int countOdd=0;
		
		for(int i=0;i<10;i++) {
			if(freq[i]%2!=0) {
				countOdd++;
			}
		}
		return countOdd<=1;
	}

}
