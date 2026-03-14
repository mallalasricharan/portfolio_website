package javaPSTJ;
import java.util.Scanner;
class Student3{
	private int rollno;
	private String name;
	private double[] marks;
	Student3(int rollno,String name,double [] marks){
		this.rollno=rollno;
		this.name=name;
		this.marks=marks;
	}
	public void display() {
		System.out.println("name= "+name);
		System.out.println("rollno= "+rollno);
		                                         for(int i=0;i<marks.length;i++)
			System.out.print(" "+marks[i]);
	}
}
public class Arraystudent4subjectmarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of students: ");
		int n=sc.nextInt();
		Student3[] st=new Student3[n];
		for(int i=0;i<n;i++) {
			System.out.println("enter the name,rollno,marks of student "+(i+1)+" :");
			String  name=sc.next();
			int rollno=sc.nextInt();
			double [] marks=new double[4];
			for(int j=0;j<marks.length;j++) {
			marks[j]=sc.nextDouble();	
			}
			st[i]=new Student3(rollno,name,marks);
		}
		for(int i=0;i<n;i++) {
		System.out.println("\n======================STUDENT "+(i+1)+" DETAILS====================");
		st[i].display();
		}
sc.close();
	}

}
                                                                          

	