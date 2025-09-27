package com.prog;

import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the value");
	int n=sc.nextInt();
	
	for(int i=1;i<=n;i++) {
	int n1=i*i*i;
	System.out.println(i+" ^ "+" 3 "+ " = " + n1);
	}
	}

	}


