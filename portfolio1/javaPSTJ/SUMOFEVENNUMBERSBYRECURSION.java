package javaPSTJ;

import java.util.Scanner;

public class SUMOFEVENNUMBERSBYRECURSION {
	public static int evensum(int n,int x) {
	    if(x>n) {
	  	   return n;
	           }else {
	          	 return x+evensum(n,x+2);
	           }
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	Scanner sc=new Scanner(System.in);
	System.out.println("enter n and x");
	int n=sc.nextInt();
	int x=sc.nextInt();
	int res=evensum(n,x);
	System.out.println("evensum ="+res);
	sc.close();
		}
	}

