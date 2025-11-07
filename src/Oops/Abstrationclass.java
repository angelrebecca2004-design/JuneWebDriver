package Oops;

abstract class car
{
	abstract public void startengine();
	abstract public void accelater();
	public void carclr()
	{
		System.out.println("white");
	}
}

class kia extends car
{

	@Override
	public void startengine() {
		System.out.println("kia engine");
		
	}

	@Override
	public void accelater() {
		System.out.println("kia accelater");
		
	}
	
}
class marathi extends car
{

	@Override
	public void startengine() {
		System.out.println("marathi engine");
	}

	@Override
	public void accelater() {
		System.out.println("marathi accelater");
		
	}
	
}


public class Abstrationclass {

	public static void main(String[] args) {
	kia ob=new kia();
	ob.accelater();
	ob.startengine();
	ob.carclr();
	marathi ob1=new marathi();
	ob.accelater();
	ob.startengine();
	ob.carclr();
	}

}
