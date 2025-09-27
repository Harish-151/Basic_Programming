package com.prog;

import java.util.Scanner;

public class Main6 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("enter a integer");
	int n=sc.nextInt();
	
	if((n >=10 && n<=99 ) || (n<=-10 && n>=-99))
		System.out.println(n+ " is a two digit number");
	else 
		System.out.println(n+ " is not a two digit number");
	
	}
}
