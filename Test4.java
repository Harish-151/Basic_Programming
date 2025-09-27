package com.prog;

import java.util.Scanner;

public class Test4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the integer1 values");
		int n=sc.nextInt();
		System.out.println("enter the integer2 values");
		int n1=sc.nextInt();
		
		String st="equal";
		if(n != n1)
			st="not Equal";
		System.out.println("Given integer is a "+st);

	}

}
