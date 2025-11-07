package Oops;

import java.util.Scanner;

interface bank
{
	void accountdeatils();
	void  balance();
	void withdraw();
	void deposit();
}
class HDFC implements bank
{
	
	int balance;
Scanner sc=new Scanner(System.in);
	@Override
	public void accountdeatils() {
		System.out.println("enter accountdeatils");
		System.out.println("enter your account number"); 
		long a1=sc.nextLong();
		System.out.println("enter your name");
		String name=sc.next();
		
	
		System.out.println(name);
		System.out.println(a1);
		
		
		
	}

	@Override
	public void balance() {
		System.out.println("enter your balance");
		int bal=sc.nextInt();
		System.out.println("balance");
		HDFC ob=new HDFC();
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter your withdrawal amount");
		int wi=sc.nextInt();
		
	
		
		
		if(balance>wi)
		{
			balance=balance-wi;
			System.out.println("After withdrawal="+balance);
		}
		else {
			System.out.println("insuffient balance");
		}
		
	}

	@Override
	public void deposit() {
		System.out.println("enter your deposit amount");
		int da=sc.nextInt();
		balance=balance+da;
		System.out.println("deposited amount"+balance);
	}

}







public class Interface3 {

	public static void main(String[] args) {
		
		HDFC ob=new HDFC();
	    ob.accountdeatils();
	    ob.balance();
	    ob.withdraw();
	    ob.deposit();
	}

}
