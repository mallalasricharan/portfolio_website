package javaPSTJ;
import java.util.Scanner;
public class StudentmarksbyusingexceptionCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
System.out.println("Enter the total marks: ");
int totalmarks=sc.nextInt();
System.out.println("Enter the number of subjects: ");
int subject=sc.nextInt();
int avg=totalmarks/subject;
System.out.println("Average of marks: "+avg);
		}
		catch(ArithmeticException e) {
			System.out.println("Error: "+e.getMessage());
		}
		System.out.println("Program continues normally");
sc.close();
	}

}                 
