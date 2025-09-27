package com.prog;

import java.util.Scanner;

public class Month {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	
		if(n==1 || n==3 || n==5 || n==7 || n==8 || n==10 || n==12)
			System.out.println(n+ " is a 31 days");
		
		else if(n== 4 || n==6 ||n==9|| n==11)
			System.out.println(n+ " as 30 days");
		
		else if (n==2)
			System.out.println(n+ " as 28/29 days");
		else 
			System.out.println("invalid month");
	}

	}

