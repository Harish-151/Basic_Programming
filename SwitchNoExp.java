package com.prog;

import java.util.Scanner;

public class SwitchNoExp {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter two integers");
	int x=sc.nextInt();
	int y=sc.nextInt();
	char op=sc.next().charAt(0);
	
	switch(op){
	case '+' : System.out.println("sum is " + (x+y));	break;
	case '-' : System.out.println("sum is " + (x-y));	break;
	case '*' : System.out.println("sum is " + (x*y));	break;
	case '/' : System.out.println("sum is " + (x/y));	break;
	case '%' : System.out.println("sum is " + (x%y));	break;
	default:System.out.println("unexpectes value");
	}

	}

}
