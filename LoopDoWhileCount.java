package com.prog;

import java.util.Scanner;

public class LoopDoWhileCount {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value: ");
	int n=sc.nextInt();
	int dc=0;
	do {
		dc++;
		n=n/10;
	}
	while(n!=0);
	System.out.println("no of digits "+dc);
	}

}
