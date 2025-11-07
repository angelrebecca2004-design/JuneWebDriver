package Oops;
class Shape
{
	public void area()
	{
		System.out.println("areas of different shapes");
	}
}
class Rectangle extends Shape
{
	int len;
	int brd;
	@Override
	
	public void area() {
		int a=len*brd;
		System.out.println("area of rectangle="+a);
		super.area();
	}
	
}
class Triangle extends Shape
{
	int len;
	int brd;

	@Override
	public void area() {
		super.area();
		int a=len*brd;
		System.out.println("area of triangle="+a);
	}
	
	
}
public class Program2 {

	public static void main(String[] args) {
		
		Rectangle ob=new Rectangle();
		ob.len=33;
		ob.brd=8;
		ob.display Rectangle();
		
		
		
		
		
	}

}
