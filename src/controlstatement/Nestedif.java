package controlstatement;

public class Nestedif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int minage=18,minweight=50;
if(minage>=18)
{
	if(minweight>=50)
	{
		System.out.println("eligible for blooding");
	}
	else
	{
		System.out.println("no eligible");
	}
}
else
{System.out.println("not eligible");

}
	}

}
