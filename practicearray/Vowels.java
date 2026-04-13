package com.practicearray;

public class Vowels {

	public static void main(String[] args) {
		char r[]= {'v','a','i','s','h','n','a','v','i'};
		int count=0;
		for (int i = 0; i < r.length; i++) {
			if('a'==r[i] || 'e'==r[i] ||'i'==r[i]||'o'==r[i] || 'u'==r[i]) {
				System.out.println(r[i]);
				count++;				
			} 
			
		}System.out.println("*****************");
		System.out.println(count);

	}

}
