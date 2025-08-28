package com.codegnan.fundamentals;
import java.util.Scanner;

public class DisountCal {
	public static void main(String args[])
	{
Scanner sc=new Scanner(System.in);
System.out.println("Enter purchase amount");
double purchaseAmount=sc.nextDouble();
double discount=(purchaseAmount>=100)?0.2:(purchaseAmount>=50)?0.1:0.0;
double discountAmount=purchaseAmount*discount;
double remainingAmount=purchaseAmount-discountAmount;
double percentDiscount=discount*100;
System.out.println("Amount after applying discount :" +remainingAmount);
System.out.println("Discount Applied is : "+percentDiscount);
}
}
