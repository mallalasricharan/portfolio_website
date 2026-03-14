package javaPSTJ;

import java.util.Scanner;

public class Exponentbyrecursion {
public static int exponent(int x,int y) {
        if(y==0 ) {
     	   return 1;
              }else {
             	 return x*exponent(x,y-1);
              }
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter x and y");
int x=sc.nextInt();
int y=sc.nextInt();
int res=exponent(x,y);
System.out.println("Exponent of "+x+" and "+y+ " is:"+res);
sc.close();
	}

}


