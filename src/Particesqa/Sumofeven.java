package Particesqa;

import java.util.Scanner;

public class Sumofeven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a=sc.nextInt();
		int evensum=0;
		int oddsum=0;
        for(int i=0;i<a;i++)
        if(i%2==0)
        	evensum+=a;
	
        else {
        	oddsum+=a;
	}
      System.out.println("sum of even number:"+evensum);
      System.out.println("sum of odd number:"+oddsum);
	}


}



