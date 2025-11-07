package Oops;
class base
{
	
String name;
int age;
}

	class student extends base
	{
		int stid;
	
       public void displaystudent()
{
	System.out.println("name="+name);
	System.out.println("age="+age);
	System.out.println("stid="+stid);
}
	}

public class InheritancePgm1 {
	
	public static void main(String[] args)
	{
		student ob=new student();
		ob.age=18;
		ob.stid=9876;
		ob.displaystudent();
	}
		

	}

	
