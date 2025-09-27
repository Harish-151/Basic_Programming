package com.prog;

import java.util.Scanner;

public class LoopWhileArmstrong {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value: ");
		int n=sc.nextInt();
		int sum=0,t=n;
		while(n!=0) {
			int d=n%10;
			sum=sum+d*d*d;
			n=n/10;
		}
		if(sum==t)
			System.out.println(t +" is an armstrong number");
		else
			System.out.println(t+ " is an not armstrong number");
	}

}
