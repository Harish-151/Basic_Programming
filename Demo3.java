package com.prog;

import java.util.Scanner;

public class Demo3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value l:");
		int l=sc.nextInt();
		System.out.println("enter the value r:");
		int r=sc.nextInt();
		System.out.println("enter the value k:");
		int k=sc.nextInt();
		int count=0;
		
		for(int i=l;i<=r;i++) {
			if (i%2==0) {
				count++;
			}
		}
		System.out.println(count);
	}

}
