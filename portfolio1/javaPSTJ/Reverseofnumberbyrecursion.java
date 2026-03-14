package javaPSTJ;

import java.util.Scanner;

public class Reverseofnumberbyrecursion {

	public static int  rev(int n,int rev) {
    if(n==0) {
  	   return rev;
           }else {
          	 return rev(n/10,rev*10+n%10) ;
           }
	}
	public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("enter n");
int n=sc.nextInt();
int res = rev(n,0);
System.out.println("reverse of a number ="+res);
sc.close();
	}
}