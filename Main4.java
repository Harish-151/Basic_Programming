package com.prog;

import java.util.Scanner;

public class Main4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		if(m>n)
			System.out.println(m+ " is bigger "+n);
		else
			System.out.println(m+ " is not bigger "+n);
		}
	}
