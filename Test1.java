package com.prog;

import java.util.Scanner;

public class Test1 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("enter the integer values");
	int n=sc.nextInt();
	String st="zero";
	if(n!=0) 
		st="non Zero";
	System.out.println(n+"is a "+st);
	}

}
