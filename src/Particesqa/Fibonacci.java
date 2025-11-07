package Particesqa;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a=sc.nextInt();
		int frist=0,second=1;
		System.out.println("Fibonacci series up to"+a+"terms");
		
		for(int i=1;i<=a;i++) {
			System.out.print(frist+" ");
			int next=frist+second;
			frist=second;
			second=next;
		}
		
	}

}
