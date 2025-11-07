package firstprogram;

public class operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("-----------Airthmetic operators---------");
		int a=20;
		int b=30;
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a*b="+(a*b));
		System.out.println("a/b="+(a/b));
		System.out.println("a%b="+(a%b));
		
		System.out.println("------Assignment operators--------");
		System.out.println(a+=b);
		System.out.println(a-=b);
		
		System.out.println("-------Relation operators---------");
		int v1=30,v2=40;
		System.out.println(v1<v2);
		System.out.println(v1>v2);
		System.out.println(v1<=v2);
		System.out.println(v1==v2);
		
		System.out.println("---------Logical operator");
		String un="ab";
		String pswd="abc123";
		System.out.println(un=="abc"&& pswd=="abc123");
		System.out.println(un=="abc" || pswd=="abc12");
		System.out.println(!(un=="abc"));
		
		System.out.println("-------Unary operator-------");
		int v3=7;
		System.out.println(v3++);
		System.out.println(v3);
		System.out.println(++v3);
		
		System.out.println("-------Ternary operator------");
		String e=v1>v2?"v1 is greater":"v2 is greater";
		System.out.println(e);
	
		
 {
		
	}
	}

}
