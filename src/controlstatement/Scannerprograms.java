package controlstatement;

import java.util.Scanner;

public class Scannerprograms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter two numbers");
int a=sc.nextInt();
int b=sc.nextInt();
int sum=a+b;
System.out.println(sum);
System.out.println("enter a character");
char c1=sc.next().charAt(0);
System.out.println(c1);
	}

}
