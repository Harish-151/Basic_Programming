package com.prog;

import java.util.Scanner;

public class Circle {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the radius of Circle");
	double r=sc.nextDouble();
	double area=3.143*r*r;
	double peri=2*3.143*r;
	System.out.println("Area of circle is: "+area);
	System.out.println("perimeter of circle: "+peri);
	}

}
