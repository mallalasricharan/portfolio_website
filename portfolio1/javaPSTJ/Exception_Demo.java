package javaPSTJ;
import java.util.Scanner;
public class Exception_Demo {
public static void  main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the value of a: ");
	int a=sc.nextInt();
	System.out.println("Enter the value of b: ");
	int b=sc.nextInt();
	try {
		int ans=(a/b);
		System.out.print("Answer: "+ans);
	}
		catch(ArithmeticException e) {
		System.out.println("Error: "+e.getMessage());
	}
	finally {
		System.out.println("\tThis is the last statement");
	}
	sc.close();
}
}
