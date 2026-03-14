package javaPSTJ;
import java .util.Scanner;
public class Product {
static int product(int a,int b, int c) {
	int product=a*b*c;
	return product;
}
public static void main(String [] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter value of a");
	int a=sc.nextInt();
	System.out.println("enter value of b");
	int b=sc.nextInt();
	System.out.println("enter value of c");
	int c=sc.nextInt();
	int result=product(a,b,c);
	System.out.print("product ="+result);
	sc.close();
}
}
