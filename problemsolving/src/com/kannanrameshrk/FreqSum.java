package com.kannanrameshrk;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FreqSum {
	public static void main(String[] args) {
//		Input: 1 1 2 3 4
//
//		Output:
//
//		1 -> 9 [2+3+4]
//		2 -> 2 [1+1] [2,3,4 occurs once. 1 occurs twice]
//
//		Input: 1 3 2 4 1 3 5 4 4
//
//		Output:
//
//		1-> 7
//
//		2-> 8
//
//		3-> 12
		Scanner input=new Scanner(System.in);
		System.out.println("Enter Number:");
		String n=input.nextLine();
		
		Map<Integer,Integer> map=new HashMap<Integer,Integer>();
		int max=0;
		for(int i=0;i<n.length();i++) {
			int c=n.charAt(i)-'0';
			if(map.containsKey(c)){
				int val=map.get(c)+1;
				map.put(c, val);
				max=Math.max(max,val);
			}else {
				map.put(c, 1);
			}
		}
		int freq=1;
		while(freq<=max) {
			
			int sum=0;
			for(Map.Entry<Integer, Integer> e:map.entrySet()) {
				if(e.getValue()==freq) {
					sum+=e.getKey();
				}
			}
			if(freq>1) {
				int tot=0;
				int i = 0;
				while(i<freq) {
					tot+=sum;
					i++;
				}
				sum=tot;
			}
			System.out.println(freq+"->"+sum);
			freq++;
			sum=0;
		}
		
	}
}
