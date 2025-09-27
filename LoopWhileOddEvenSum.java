package com.prog;

import java.util.Scanner;

public class LoopWhileOddEvenSum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value: ");
		int n=sc.nextInt();
		int i=1;
		int odd=0;
		int even=0;
		while(i<=n) {
			if(i%2==0)
				even += i;
			else
				odd += i;
			i++;
		}
		System.out.println("sum of odd numbers "+ odd);
		System.out.println("sum of even numbers "+ even);
	}

}
