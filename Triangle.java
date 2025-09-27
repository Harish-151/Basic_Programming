package com.prog;

import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Side A:");
		double a=sc.nextDouble();
		System.out.println("Enter Side B:");
		double b=sc.nextDouble();
		System.out.println("Enter Side C:");
		double c=sc.nextDouble();
		double perimeter=a+b+c;
		System.out.println("Perimeter of triangle is :"+perimeter);
	}
}
