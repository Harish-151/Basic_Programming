package com.prog;

import java.util.Scanner;

public class Main5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value:");
		int n=sc.nextInt();
		int n1=n/10;
		if(n1==0)
			System.out.println(n+ " is digit");
		else
			System.out.println(n+ " is a number");
		}
	}