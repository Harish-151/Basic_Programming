package com.prog;

import java.util.Scanner;

public class ArmStrong {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number:");
	int n=sc.nextInt();
	boolean rs=isArmStrong(n);
	if(rs)
		System.out.println(n+ " is an armstrong number");
	else
		System.out.println(n+" is not an armstrong number");		
	
	}
	static boolean isArmStrong(int x) {
//		int ct=(x+"").length();
		int ct=countDigits(x);
		int sum=0,t=x;
		do {
			int d=x%10;
//			sum=sum+ (int) Math.pow(d,ct);
			sum=sum+getpow(d,ct);
//			ct--;                //diserium number- sum of power of each number
			x=x/10;
	}while(x!=0);
		return sum==t;
	}
	
	static int countDigits(int x) {
		int count=0;
		do {
			count++;
			x=x/10;
		}while(x!=0);
		return count;
	}
	
	static int getpow(int n,int p) {
		int prod=1;
		while(p>0) {
		prod=prod*n;
		p--;
	}
	return prod;
}
}
