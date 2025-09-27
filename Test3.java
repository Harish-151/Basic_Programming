package com.prog;

import java.util.Scanner;

public class Test3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the integer values");
		int n=sc.nextInt();
		
		String st="odd";
		if(n %2 ==0)
			st="even";
		System.out.println(n+" is a "+st);

	}

}
