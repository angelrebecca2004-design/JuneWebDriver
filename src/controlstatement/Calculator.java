package controlstatement;

import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();

char c='*';
switch(c)
{
case '+':System.out.println(a+b);
break;
case '-':System.out.println(a-b);
break;
case '*':System.out.println(a*b);
break;
case '/':System.out.println(a/b);
break;
case '%':System.out.println(a%b);
break;
default:System.out.println("invalid choice");
}
	}

}
