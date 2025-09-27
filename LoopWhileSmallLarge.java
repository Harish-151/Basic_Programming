package com.prog;

import java.util.Scanner;

public class LoopWhileSmallLarge {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("find the largest and smallest");
	int n=sc.nextInt();
	int s=n%10,l=n%10;
	
	while(n!=0) {
		int x=n%10;
		if(x>l)
			l=x;
		if(x<s)
			s=x;
		n=n/10;
	}
	System.out.println("smallest "+s);
	System.out.println("largest "+l);
	}

}
