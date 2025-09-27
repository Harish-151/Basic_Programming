package com.prog;

import java.util.Scanner;

public class Demo2 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	do {
		System.out.println("1.check for prime");
		System.out.println("2.odd or Even");
		System.out.println("3.Sum of Digits");
		System.out.println("4.Exit");
		
		int choice=sc.nextInt();
		switch(choice) {
		case 1:System.out.println("enter the number");
			int n=sc.nextInt();
			int count=1;
			for(int i=1;i<=n/2;i++) {
			if(n%i==0)
			count ++;
			}
			if(count==2) {
				System.out.println(n +"is a prime number");
			}
			else
				System.out.println(n+ " is not a prime");
			break;

			
		case 2:System.out.println("enter the number");
			int num=sc.nextInt();
			if (num % 2==0) {
				System.out.println(num +" is even");
			}
			else {
				System.out.println(num +" is odd");
			}
			
		case 3:System.out.println("enter the number");
		int n1=sc.nextInt(); 
		int sum=0;
		while(n1!=0) {
			int d=n1%10;
			sum=sum+d;
			n1=n1/10;
		}
		System.out.println("sum of digits "+ sum);
		
		case 4:return;
		default: System.out.println("invalid");
		}	
	}while(true);
}
}
