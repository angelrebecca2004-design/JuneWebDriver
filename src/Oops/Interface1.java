package Oops;
interface Basicanimal
{
	void eat();
	void sleep();
}

class Monkey
{
	public void Jump()
	{
		System.out.println("jump");
	}
	public void bite()
	{
		System.out.println("bite");
	}

}
		
	
class Human1 extends Monkey implements Basicanimal
{

	@Override
	public void eat()
	{
	System.out.println("eating");
		
	}

	@Override
	public void sleep() {
		System.out.println("sleep");
		
	}
	
}





	


public class Interface1 {

	

	
	public static void main(String[] args) {
	
		
		Human1 ob=new Human1();
		ob.bite();
		ob.sleep();
		ob.Jump();
		
	
			
	}
			
}

	

