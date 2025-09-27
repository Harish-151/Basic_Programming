package com.prog;

//menu-driven program

import java.util.Scanner;
public class Tasks {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	do {
		System.out.println("1.send text");
		System.out.println("2.send media");
		System.out.println("3.make a call");
		System.out.println("4.exit");
		
		int choice=sc.nextInt();
		switch(choice) {
		case 1: System.out.println("send msg");
		break;
		case 2: System.out.println("send media");
		break;
		case 3: System.out.println("make a call");
		break;
		case 4:
			return;
			default:
				System.out.println("invalid choice");
		}
	}
		while(true);
	}
}