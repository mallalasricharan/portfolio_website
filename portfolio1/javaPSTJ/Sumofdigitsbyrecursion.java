package javaPSTJ;

import java.util.Scanner;

public class Sumofdigitsbyrecursion {
	public static int sum(int n) {
	    if(n<10) {
	  	   return n;
	           }else {
	          	 return(n%10)+sum(n/10) ;
	           }
		}
		public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter n");
	int n=sc.nextInt();
	int res = sum(n);
	System.out.println("sum of digits = "+res);
	sc.close();
		}
}