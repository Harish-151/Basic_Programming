package com.prog;

import java.util.Scanner;

public class Demo4 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value");
	int m=sc.nextInt();
	int n=sc.nextInt();
	
	for(int i=1;i<=n/2;i++) {
		if(i%m==0 && i%n==0)
			System.out.println(i);
	}
	}

}
