package Particesqa;

import java.util.Scanner;

class positvenegative
{
	
}

public class Positiveornegative {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number.");
		int num = sc.nextInt();
		if(num>0)
			System.out.println("postive");
		else if (num<0)
			System.out.println("negative");
		else
			System.out.println("zero");

	}

}
