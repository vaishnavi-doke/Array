package com.practicearray;

public class BigNum {

	public static void main(String[] args) {
		int r[]= {33,45,65,67,78,99};
		int num=r[0];
		for (int i = 0; i < r.length; i++) {
			if(num<r[i]) {
				num=r[i];
			}
			
		}System.out.println(num);
	

}
}
