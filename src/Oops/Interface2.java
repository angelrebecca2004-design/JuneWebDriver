package Oops;

interface Tvremote
{
	void buttonoff();
	void volumeup();
	void volumedown();
}
interface smartTvremote
{
	void youtube();
	void radio();
}

class Tv implements smartTvremote
{

	@Override
	public void youtube() {
		System.out.println("youtube");
		
	}

	@Override
	public void radio() {
		System.out.println("radio");
		
	}
	
}






public class Interface2 {

	public static void main(String[] args) {
		
Tv ob=new Tv();
ob.youtube();
ob.radio();
	}

}
