package com.prog;

import java.util.Scanner;

public class LoopWhileMul3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value: ");
		int n=sc.nextInt();
		int i=1;
		while(i<=n) {
			if(i%3==0)
			System.out.println(i);
			i++;
		}

	}

}
