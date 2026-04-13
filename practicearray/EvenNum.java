package com.practicearray;

public class EvenNum {

	public static void main(String[] args) {
		int r[]= {12,73,4,6,16,9,8};
		int count=0;
		for (int i = 0; i < r.length; i++) {
			if(r[i]%2==0) {
				System.out.println(r[i]);
				count++;
			}
					}
		System.out.println("Total Count of Even = " + count);


	}

}
