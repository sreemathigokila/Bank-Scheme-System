package com.wipro.bank.main;
import java.util.Scanner;
import com.wipro.bank.service.BankService;
public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Tenure:");
		int tenure=sc.nextInt();
		System.out.print("Enter Principal:");
		float principal=sc.nextFloat();
		System.out.print("Enter age:");
		int age=sc.nextInt();
		System.out.print("Enter gender:");
		String gender=sc.next();
		BankService bs=new BankService();
		bs.calculate(principal,tenure,age,gender);
	}
}
