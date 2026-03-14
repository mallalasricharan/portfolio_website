package javaPSTJ;
class student{
	private int number;
	private String name;
	private String department;
	private int marks;
	public void getdetails(int n,String s,String dept,int m) {
		number=n;
		name=s;
		department=dept;
		marks=m;
	}
	public void printdetails() {
		System.out.println("roll number:"+number);
		System.out.println("name:"+name);
		System.out.println("department:"+department);
		System.out.println("marks:"+marks);
	}
}

public class Studentdemo {
public static void main(String[] args) {
		student s=new student();
		s.getdetails(1,"ramesh","ECE",90);
		s.printdetails();
		System.out.println("=== new student ===");
		student s1=new student();
		s1.getdetails(2,"raju","CSE",95);
		s1.printdetails();
	


	}

}
