package com.prog;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();

        if (isPrime(num)) {
            System.out.println(num + " is a Prime Number.");
        } else {
            System.out.println(num + " is NOT a Prime Number.");
        }
	}
        
        static boolean isPrime(int n) {
//            if (n <= 1)
//            	return false;  // 0 and 1 are not prime
//
//            for (int i = 2; i*i <= n; i++) {
//                if (n % i == 0) 
//                	return false; 
//            }
//
//            return true;
        	
        	if(n<=1)
        		return false;
        	if(n%2 == 0)
        		return n==2;
        	if(n%3 == 0)
        		return n==3;
        	for(int i=5; i*i<=n; i=i+6) {
        		if(n%i == 0 || n%(i+2)==0)
        			return false;
        	}
        	return true;
         }
}
