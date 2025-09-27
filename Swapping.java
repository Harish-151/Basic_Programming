package com.prog;

public class Swapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=5;
		int b=8;
		System.out.println("before swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swapping");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
	}

}
