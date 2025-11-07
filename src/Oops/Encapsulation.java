package Oops;

class student2
{
	private int stid;
	private String stname;
	public int getStid() {
		return stid;
	}
	public void setStid(int stid) {
		this.stid = stid;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		student2 ob=new student2();
		ob.setStid(101);
		System.out.println(ob.getStid());
		ob.setStname("Anand");
		System.out.println(ob.getStname());
	}

}
