package com.prog;

import java.util.Scanner;

public class Main7 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter 4 subjects marks");
	int a=sc.nextInt();
	int b=sc.nextInt();
	int c=sc.nextInt();
	int d=sc.nextInt();
	
	if(a<35||b<35||c<35||d<35)
		System.out.println("fail");
	else
		System.out.println("pass");

	}

}
