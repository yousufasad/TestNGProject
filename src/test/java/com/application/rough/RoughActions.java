package com.application.rough;

public class RoughActions {

	public static void main(String[] args) {
		int [] a = new int[5];
		a[0] = 1;
		a[1] = 3;
		a[2] = 5;
		
		int sum=0;
		
		for(int i=0; i<5; i++)
		{
			sum = sum + a[i];
			System.out.println(a[i]);

		}
		System.out.println("Total "+sum);

	}

}
