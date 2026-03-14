package javaPSTJ;
class employee{
	private int employeeid;
	private String name;
	private String desgination;
	private double salary;
	public void getdetails(int id,String s,String d,double sal) {
		employeeid=id;
		name=s;
		desgination=d;
		salary=sal;
	}
	public void printdetails() {
		System.out.println("employee id number:"+employeeid);
		System.out.println("name:"+name);
		System.out.println("desgination:"+desgination);
		System.out.println("salary:"+salary);
	}
}
public class Employeedemo {

	public static void main(String[] args) {
		employee e=new employee();
		e.getdetails(1,"ramesh","ECE",90);
		e.printdetails();
		System.out.println("=== new employee ===");
		employee e1=new employee();
		e1.getdetails(2,"raju","CSE",95);
		e1.printdetails();
	


	}

}

