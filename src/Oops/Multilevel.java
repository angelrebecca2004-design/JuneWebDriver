package Oops;

class Animal
{
	public void animalmethod()
	{
		int a;
		System.out.println("Animalmethod");
	}
}
class Tiger extends Animal
{
	public void Tigermethod()
	{
		int b;
		System.out.println("Tigermethod");
	}
	class BabyTiger extends Tiger
	{
		public void BabyTigermethod()
		{
			int c;
			System.out.println("BabyTigermethod");
		}
	}
}
public class Multilevel {

	

	public static void main(String[] args) {
		Animal ob=new Animal();
		ob.Animal();
		ob.BabyTigermrthod();

	}

}
