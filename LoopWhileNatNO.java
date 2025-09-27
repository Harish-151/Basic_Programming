package com.prog;

import java.util.Scanner;

public class LoopWhileNatNO {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value: ");
		int n=sc.nextInt();
		int sum=0, i=1;
		while(i<=n) {
			sum=sum+i;
			i++;
		}
		System.out.println("sum");

	}

}
