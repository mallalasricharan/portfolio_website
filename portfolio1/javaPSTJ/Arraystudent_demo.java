package javaPSTJ;
import java.util.Scanner;
class Student1{
	private int rollno;
	private String name;
	private double percentage;
	Student1(int rollno,String name,double percentage){
		this.rollno=rollno;
		this.name=name;
		this.percentage=percentage;
	}
	public void display() {
		System.out.println("name= "+name);
		System.out.println("rollno= "+rollno);
		System.out.println("percenatage= "+percentage);
		System.out.println("----------------------------------------------------");
	}
}
public class Arraystudent_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of students: ");
		int n=sc.nextInt();
		Student1 [] st=new Student1[n];
		for(int i=0;i<n;i++) {
			System.out.println("enter the name,rollno,percentage of student "+(i+1)+" :");
			String  name=sc.next();
			int rollno=sc.nextInt();
			double percentage=sc.nextDouble();
			st[i]=new Student1(rollno,name,percentage);
		}
		for(int i=0;i<n;i++) {
		System.out.println("\n======================STUDENT "+(i+1)+" DETAILS====================");
		st[i].display();
		}
sc.close();
	}

}
