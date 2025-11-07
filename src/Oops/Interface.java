package Oops;
interface bike
{
	public void startengine();
	void acceleration();
}
interface bike2
{
	void bikepart();
}
	
	
	class honda implements bike,bike2
	{
		@Override
		public void startengine() {
			System.out.println("honda engine");
			
		}

		@Override
		public void acceleration() {
			System.out.println("honda acceleration");
			
		}

		@Override
		public void bikepart() {
			System.out.println("bikeparts");
			
		}
	
	}


public class Interface {

	public static void main(String[] args) {
	honda ob=new honda();
	ob.acceleration();
	ob.startengine();
	

	}

}
