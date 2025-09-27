package com.prog;

import java.util.Scanner;

public class Test2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the integer values");
		int n=sc.nextInt();
		String st="Positive";
		if(n<0)
			st = "Negative";
			System.out.println(n +" is a "+st);
	}
}
