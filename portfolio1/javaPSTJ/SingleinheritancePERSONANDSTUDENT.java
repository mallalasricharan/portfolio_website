package javaPSTJ;
class Person{
	String name;
	int age;
	Person(String name,int age){
		this.name=name;
		this.age=age;
	}
	public void display() {
		System.out.println("name= "+name);
		System.out.println("age= "+age);
	}
}
class Student5 extends Person{
long rollno;
	int marks;
	Student5(String name,int age,long rollno,int marks){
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

public class SingleinheritancePERSONANDSTUDENT {

	public static void main(String[] args) {
	Person p=new Person("vamsi",17);
	p.display();
	Student5 s=new Student5("vamsi",14,2510030241L,50);
   s.display();
	}

}
