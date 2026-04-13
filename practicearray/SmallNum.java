package com.practicearray;

public class SmallNum {

	public static void main(String[] args) {
		int r[]= {66,22,44,33,88,56};
		int num=r[0];
		for (int i = 0; i < r.length; i++) {
			if(num>r[i]) {
				num=r[i];
				
			}
			
		}System.out.println(num);
				
		
	}

}
