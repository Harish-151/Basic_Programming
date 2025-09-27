package com.prog;

import java.util.Scanner;

public class MethodSumOfDigits {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value of n:");
	int n= sc.nextInt();
	int sd=getSumOfDigits(n);
	System.out.println("sum of digits "+n+ " is "+sd);

	}

static int getSumOfDigits(int x) {
	int sum=0;
	while(x!=0) {
		int d=x%10;
		sum=sum+d;
		x=x/10;
	
	}
	return sum;
}
}
