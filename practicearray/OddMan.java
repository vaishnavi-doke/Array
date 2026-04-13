package com.practicearray;

public class OddMan {

	public static void main(String[] args) {
		int r[]={22,34,66,55,88,99};
		int count=0;
		for (int i = 0; i < r.length; i++) {
			if(r[i]%2==0) {
				System.out.println(r[i]);
				count++;
				
			}
		}System.out.println("***************");
		System.out.println("Total count = " + count);
	}

}
