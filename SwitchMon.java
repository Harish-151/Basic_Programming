package com.prog;

import java.util.Scanner;

public class SwitchMon {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the month number");
	int a=sc.nextInt();
	
	switch(a) {
	case 1: System.out.println(a+ " as 31 days in a month"); 
	break;
	case 2: System.out.println(a+ " as 28/29 days in a month");
	break;
	case 3: System.out.println(a+ " as 31 days in a month");
	break;
	case 4: System.out.println(a+ " as 30 days in a month");
	break;
	case 5: System.out.println(a+ " as 31 days in a month"); 
	break;
	case 6: System.out.println(a+ " as 30 days in a month");
	break;
	case 7: System.out.println(a+ " as 31 days in a month");
	break;
	case 8: System.out.println(a+ " as 31 days in a month");
	break;
	case 9: System.out.println(a+ " as 30 days in a month");
	break;
	case 10: System.out.println(a+ " as 31 days in a month");
	break;
	case 11: System.out.println(a+ " as 30 days in a month");
	break;
	case 12: System.out.println(a+ " as 31 days in a month");
	break;
	
	default: System.out.println("default month" + a);
	
	
//	case 1:
//	case 3:
//	case 5:
//	case 7:
//	case 8:
//	case 10:
//	case 12:System.out.println("31days");
	
	}
	}
}
