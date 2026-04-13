package com.practicearray;

public class SecondLargestNumber {
	public static void main(String[] args) {
		int arr[]={11,12,33,66,77,55};
		int first=Integer.MIN_VALUE;
		int second=Integer.MIN_VALUE;
		for(int num:arr) {
			if(num>first) {
				second=first;
				first=num;
			}else if(num>second && num!=first) {
				second=num;
				
			}
			
		}
		if(second==Integer.MIN_VALUE) {
			System.out.println("No second value is here");
		}else {
			System.out.println("Second Largest Number is :"+ second);
		}
		
		
		
		
	}
}

