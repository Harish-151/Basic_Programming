package com.prog;

import java.util.Scanner;

public class CondLeap {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the value");
	int y=sc.nextInt();
	
	String res=(y%4==0 && y%100!=0 || y%400==0) ? "leap year" : "not";
    System.out.println(res);
	}

}
