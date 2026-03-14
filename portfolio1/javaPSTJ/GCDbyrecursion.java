package javaPSTJ;
import java.util.Scanner;
public class GCDbyrecursion {
	public static int gcd(int a,int b) {
           if( b/a==0) {
        	   return b;
                 }else {
                	 return gcd(b,a%b);
                 }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter a and b");
int a=sc.nextInt();
int b=sc.nextInt();
int res=gcd(a,b);
System.out.println("GCD "+a+" and "+b+ " is :"+res);
sc.close();
	}

}
            