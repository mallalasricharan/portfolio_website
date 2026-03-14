package javaPSTJ;

import java.util.Scanner;

public class Fibonacciseriesbyrecursion {
	public static int fibonacci(int n) {
    if(n<=1) {
  	   return n;
           }else {
          	 return fibonacci(n-1)+fibonacci(n-2) ;
           }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter n");
int n=sc.nextInt();
int res=fibonacci(n);
System.out.println("Fibonacci series ="+res);
sc.close();
	}
}

