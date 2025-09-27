package com.prog;

import java.util.Scanner;

public class LoopWhileName {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the name:");
	String name=sc.next();
	System.out.println("enter how many times print");
	int n=sc.nextInt();
	
	int count=1;
	while(count<=n) {
		System.out.println(count +" "+ name);
		count++;
	}
	}

}
