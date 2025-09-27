package com.prog;

import java.util.Scanner;

public class SwitchChar {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter a character");
	char op=sc.next().toLowerCase() .charAt(0);
	
	switch(op) {
	case 'a':
	case 'e':
	case 'i':
	case 'o':
	case 'u':System.out.println("vowel");
	break;
	default: System.out.println("not vowel");
	}
	}

}
