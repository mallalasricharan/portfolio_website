package javaPSTJ;
import java.util.Scanner;
public class Recursionmethod {
     static int factorial(  int  n) {
		if(n==0||n==1)
		{
		return 1;	
		}else {
			return n*factorial(n-1);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.print("enter integers");
int  n=sc.nextInt();
		int result=factorial(n);
		System.out.println("Factorial of "+n+" is :"+result);
		sc.close();
	}

}
