package javaPSTJ;

import java.util.Scanner;

public class Sumofarrayelementsbyrecursion {
	public static int sumarray(int n,int a[]) {
	    if(n==1) {
	  	   return a[0];
	           }else {
	          	 return a[n-1]+sumarray(n-1,a);
	           }
		}
		public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter n");
	int n=sc.nextInt();
	int []a=new int[n];
	for(int i=0;i<n;i++)
		a[i]=sc.nextInt();
	int res= sumarray(n,a);
	System.out.println("sum of digits = "+res);
	sc.close();
		}
}