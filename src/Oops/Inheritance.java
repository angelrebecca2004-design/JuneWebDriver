package Oops;
class members
{
	String name;
	String address;
	int phoneno;
	int age;
	double salary;
	
	public void display()
	{
		System.out.println("name="+name);
		System.out.println("age="+age);
		System.out.println("phoneno="+phoneno);
		System.out.println("salary="+salary);
		System.out.println("address="+address);
	}
}
class employee extends members
{
	String department;
	
}
class maneger extends members
{
	String specialisation;
}
	
	
	
			

public class Inheritance {

	public static void main(String[] args) {
		
		employee emp1 =new employee();
		emp1.name="Beena";
		emp1.address="kottayam";
		emp1.age=21;
		emp1.salary=45000;
		emp1.display();
		
		maneger man1 =new maneger();
		man1.name="joyal";
		man1.address="pala";
		man1.age=25;
		man1.salary=58800;
		man1.display();
	}
	
	}
	
	
