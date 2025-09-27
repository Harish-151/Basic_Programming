package com.prog;

import java.util.Scanner;

public class LoopDoWhileAvg {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number:");
	int n=sc.nextInt();
	int count=0,sum=0;
	do {
		int d=n%10;
		sum=sum+d;
		count++;
		n=n/10;
	}
	while(n!=0);
	System.out.println(sum/count);
	}

}
