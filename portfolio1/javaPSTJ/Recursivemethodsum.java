package javaPSTJ;

import java.util.Scanner;

public class Recursivemethodsum {
	public static int sum(int n) {
		if(n==1) {
			return 1;
		}else {
			return n+sum(n-1);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number");
		int n=sc.nextInt();
		int result=sum(n);
		System.out.print("sum = "+result);
sc.close();
	}

}
