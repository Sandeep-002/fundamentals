package com.codegnan.fundamentals;
import java.util.Scanner;
public class TernaryDemo {

	public static void main(String[] args) {
		int a;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		a=sc.nextInt();
		//String b=((a%2)==0)?"Even":"Odd";
		//System.out.println(b);
		System.out.println(((a%2)==0)?"Even":"Odd");
		

	}

}
