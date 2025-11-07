package controlstatement;

import java.util.Scanner;

public class Scannerstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String c=sc.next();
		System.out.println(c);
		System.out.println("enter a string ");
		sc.nextLine();
	    String fullname=sc.nextLine();
	    System.out.println(fullname);
	}

}
