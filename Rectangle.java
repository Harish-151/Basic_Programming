package com.prog;

import java.util.Scanner;

public class Rectangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a length");
		int a=sc.nextInt();
		System.out.println("Enter the Breadth");
		int b=sc.nextInt();
		int area=a*b;
		int perimeter=2*(a+b);
		System.out.println("Area of Rectangle is: "+area);
		System.out.println("Perimeter of Rectangle is :"+perimeter);
	}
}
