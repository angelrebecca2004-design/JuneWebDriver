package Particesqa;

import java.util.Scanner;

class Gradecalc{
	
}

public class Gradecalculation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter marks");
		int marks=sc.nextInt();
		if (marks>=95)
		{
			System.out.println("A+");
		}
			
		else if(marks>80 && marks>90)
		{
			System.out.println("A");
		}
		else if(marks>70 && marks<80)
		{
			System.out.println("B+");
		}
		else
		{
			System.out.println("C");
		}
	}

}
