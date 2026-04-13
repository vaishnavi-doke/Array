package com.practicearray;

public class Avg {

	public static void main(String[] args) {
		int r[]= {11,12,13,15,16,17};
		int sum=0;
		for (int i = 0; i < r.length; i++) {
			
				sum=sum+r[i];
			
			
			
		}
		double avg=sum/r.length;
		System.out.println(avg);

	}

}
