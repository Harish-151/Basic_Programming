package com.prog;

import java.util.Scanner;

public class MethodBiggSmall {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the number");
	int n=sc.nextInt();
	
	int res=SumDiff(n);
	System.out.println("Difference between biggest and smallest digit is: " + res);
	}
	
	static int SumDiff(int n) {
		int biggest = n % 10;
	    int smallest = n % 10;
	    while (n != 0) {
	    	int x = n % 10;
	        if (smallest > x)
	          smallest = x;
	        else if (biggest < x)
	           biggest = x;
	        n = n / 10;
		    }
        return biggest - smallest;		
	}
	
}


