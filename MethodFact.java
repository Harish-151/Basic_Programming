package com.prog;

import java.util.Scanner;

public class MethodFact {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value of n:");
		int n= sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println(i + "! = "+ getFact(i));
		}
	}
static int getFact(int x) {
	int fact=1;
	while(x>1) {
		fact=fact*x;
		x--;
	}
	return fact;
}

}
