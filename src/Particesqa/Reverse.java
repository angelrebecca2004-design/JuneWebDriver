package Particesqa;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a=sc.nextInt();
		int rev=0;
		while(a!=0)
		{
		rev=rev*10+a%10;
		a/=10;
	}
 System.out.println("reversed"+rev);
}
}