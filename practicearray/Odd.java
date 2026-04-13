package com.practicearray;

public class Odd {

	public static void main(String[] args) {
		int r[]= {1,3,5,4,7,19,15,17};
		int count=0;
		for (int i = 0; i < r.length; i++) {
			if(r[i]%2!=0) {
				System.out.println(r[i]);
				count++;
			}
		}
		System.out.println("Total count of Odd = " + count);

	}

}
