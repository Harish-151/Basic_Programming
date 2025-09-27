package com.prog;

import java.util.Scanner;

public class SwitchDay {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("enter the day number:");
	int day=sc.nextInt();
	
	switch(day){
	case 1: System.out.println("Sunday");
	case 2: System.out.println("monday");
	break;
	case 3: System.out.println("tuesday");
	case 4: System.out.println("wednesday");
	break;
	case 5: System.out.println("thursday");
	case 6: System.out.println("friday");
	case 7: System.out.println("Saturday");
	default: System.out.println("unexpected day number");
	}
	}

}
