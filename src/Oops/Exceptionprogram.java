package Oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exceptionprogram {

	public static void main(String[] args) throws FileNotFoundException {
		
		FileInputStream f=new FileInputStream("E.//Book1.mnb");
		
		try {
		int a=30,b=0;
		int c=a/b;
		System.out.println(c);
		}
catch(Exception e)
		{
	System.out.println("arithmetic exception");
	System.out.println(e.getMessage());
		}
		System.out.println("end");
		
		
		try {
			String s=null;
			System.out.println(s.length());
		}catch(Exception e)
		{
			System.out.println("Nullpointexception");
		}
	
try {
	int []num= {1,2,3};
	int z=num[7];
}catch(Exception e)
{
	System.out.println("arryay indexof exception");
	System.out.println(e.getMessage());
}
	}
}













