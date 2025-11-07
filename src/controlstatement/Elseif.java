package controlstatement;

public class Elseif {

	public static void main(String[] args) {
	int a=6,b=3,c=9;
	if(a>b && a>c)
	{
	System.out.println("a is greater");
	}
	else if(b>a && b>c)
	{
		System.out.println("b is greater");
	}
	else if (c>a && c>b)
	{
	System.out.println("c is greater");
	}
	}
}
