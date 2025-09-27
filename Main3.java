package com.prog;

import java.util.Scanner;

public class Main3 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter two int value:");
	int m=sc.nextInt();
	int n=sc.nextInt();
	if(m==n)
		System.out.println(m+ " is equal to "+n);
	else
		System.out.println(m+ " is not equal to "+n);
		}

	}
