package com.prog;

import java.util.Scanner;

public class Test5 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the integer1 values");
		int n=sc.nextInt();
		System.out.println("enter the integer2 values");
		int n1=sc.nextInt();
		
		String st="Bigger than";
		if(n < n1)
			st="less than";
		System.out.println(n+ " is "+st + n1);
		
		
		int big=n;
		if(n1 > big)
			big=n1;
		System.out.println("Biggest is "+big);

	}

}
