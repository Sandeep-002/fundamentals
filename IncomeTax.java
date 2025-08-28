package com.codegnan.fundamentals;
import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter income : ");
		double sal=sc.nextDouble();
		double tax=(sal<300000)?(sal*0.05):(sal>=300000 && sal<=1000000)?(sal*0.10):(sal*0.15);
		double total=(sal>2000000)?(tax*0.99):tax;
		System.out.println(" TAx Amount is : "+total);
	}

}
