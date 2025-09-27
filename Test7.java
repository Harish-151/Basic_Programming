package com.prog;

import java.util.Scanner;

public class Test7 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the integer1 values");
		int n=sc.nextInt();
		System.out.println("enter the integer2 values");
		int n1=sc.nextInt();
		int diff = n-n1;
		String st ="Positive";
		if (n<n1)
			st="negative";
		System.out.println(diff + ","+st);
	}

}
