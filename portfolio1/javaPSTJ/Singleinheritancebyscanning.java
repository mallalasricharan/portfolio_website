package javaPSTJ;
import java.util.Scanner;
class Person1{
      String name;
      int age;
	Person1(String name,int age){
		this.name=name;
		this.age=age;
	}
	public void display() {
		System.out.println("name= "+name);
		System.out.println("age= "+age);
	}
}
class Student6 extends Person{
      long rollno;
	  int marks;
	Student6          (String name,int age,long rollno,int marks){
		super(name,age);
		this.rollno=rollno;
		this.marks=marks;
	}
	public void display() {
		super.display();
		System.out.println("rollno= "+rollno);
		System.out.println("marks= "+marks);
	}
}

public class Singleinheritancebyscanning {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name: ");
		String name=sc.next();
		System.out.println("Enter the age:");
		int age=sc.nextInt();
		System.out.println("Enter the roll number:");
		long rollno=sc.nextLong();
		System.out.println("Enter the marks:");
		int marks=sc.nextInt();
		Person p=new Person(name,age);
		p.display();
		Student5 s=new Student5(name,age,rollno,marks);
		s.display();
		sc.close();
	}
}
