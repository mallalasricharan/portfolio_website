package javaPSTJ;
import java.util.Scanner;
public class Concatenatebymethod {
	static  String concatenate (String s1,String s2) {
		String s3=s1+s2;
		return s3;
				}
	public static void main(String [] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter s1");
		String s1=sc.next();
		System.out.println("enter s2");
		String s2=sc.next();
		String result=concatenate(s1,s2);
		System.out.println("Concatenate ="+result);
sc.close();

	}
}
