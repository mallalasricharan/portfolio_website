package javaPSTJ;
class Student{
	private int rollno;
	private String name;
	static double tfee=50000.0;
	static double lfee=2000.0;
	Student(int rollno,String name){
		this.rollno=rollno;
		this.name=name;
	}
	public static double annualfee() {
		double totalfee=tfee+lfee;
		return totalfee;
	}
	public void display() {
		System.out.println("roll number= "+rollno);
		System.out.println("Nmae= "+name);
	}
}

public class Schoolmanagementsystem {
	public static void main(String [] args) {
		Student s1=new Student(123," vamsi");
		s1.display();
		System.out.println(" Total fee = "+Student.annualfee());
	}

}
