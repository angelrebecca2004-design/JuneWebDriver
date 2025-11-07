package Oops;

class parent
{
	int a;

public void parentmethod()
{
	
	System.out.println("parentmethod");
}
}

class child extends parent
{
	int b;

	public void childmethod()
	{
		System.out.println("childmethod");
	}
}







public class Singlelevelinheritance {

	public static void main(String[] args) {
		
		child ob=new child();
		ob.childmethod();
		ob.parentmethod();
	}


}
