package com.prog;

import java.util.Scanner;

public class Aithm {

	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			
			System.out.println("enter two integer value:");
			int a=sc.nextInt();
			int b=sc.nextInt();
			
			System.out.println(a+"+"+b+"="+(a+b));
			System.out.println(a+"-"+b+"="+(a-b));
			System.out.println(a+"*"+b+"="+a*b);
			System.out.println(a+"/"+b+"="+a/b);
			System.out.println(a+"%"+b+"="+a%b);


	char ch=sc.next().charAt(0);

	}

}
