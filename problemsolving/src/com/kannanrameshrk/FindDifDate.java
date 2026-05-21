package com.kannanrameshrk;

import java.util.Scanner;

public class FindDifDate {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		
		System.out.println("Enter Two days:(dd-mm-yyyy)");
		String day1=input.nextLine();
		String day2=input.nextLine();
		
		
		int d1=convertDate(day1);
		int d2=convertDate(day2);
		
		long dayBetween=Math.abs(d2-d1);
		System.out.println(dayBetween);
	}

	private static int convertDate(String date) {
		String[] arr=date.split("-");
		int day=Integer.parseInt(arr[0]);
		int year=Integer.parseInt(arr[2]);
		
		int month=getMonth(arr[1].toUpperCase());
		
		int days=0;
		
		for(int i=0;i<year;i++) {
			days+=isLeapYear(i)?366:365;
		}
		  int[] monthDays = {
		            31, 28, 31, 30, 31, 30,
		            31, 31, 30, 31, 30, 31
		        };
		  
		  if(isLeapYear(year)) {
			  monthDays[1]=29;
		  }
		  
		  for(int i=0;i<month-1;i++) {
			  days+=monthDays[i];
		  }
		  days+=day;
		return days;
	}

	private static boolean isLeapYear(int i) {
		
		return (i%400==0) || (i%4==0&& i%100!=0);
	}

	private static int getMonth(String month) {
		String mon[]= {"JAN","FEB","MAR","APR","MAY","JUN","JUL","AUG","SEP","OCT","NOV","DEC"};
		
		for(int i=0;i<mon.length;i++) {
			if(mon[i].equals(month)) {
				return i+1;
			}
		}
		return -1;
	}

}
