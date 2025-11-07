package Oops;

class  phone2
{
 public void call()
 {
	 System.out.println("calling");
 }
}
class samsung extends phone2
{

	@Override
	public void call() {
		System.out.println("samsung calling");
		super.call();
	}
	
	}

public class Overraiding {

	public static void main(String[] args) {
		
	
samsung ob=new samsung();
ob.call();
}
}