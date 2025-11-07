package Arrays;

public class Class {
	int bankaccount;
	String holdername;
	int balance;
	
	public Class(int bankaccount,String holdername,int balance)
	{
		this.bankaccount=bankaccount;
		this.holdername=holdername;
		this.balance=balance;
		
	}
	public void display()
	{
		System.out.println("bankaccount="+bankaccount);
		System.out.println("holdername="+holdername);
		System.out.println("balance="+balance);
	}
	

	public static void main(String[] args) 
	{
		Class B1=new Class(101,"Anand",50000);
		B1.display();
		Class B2=new Class(102,"Angel",500000);
		B1.display();
		Class B3=new Class(103,"Anu",55000);
		B1.display();
		
	}

}
