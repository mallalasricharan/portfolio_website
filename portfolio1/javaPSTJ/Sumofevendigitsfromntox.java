package javaPSTJ;
import java.util.Scanner;
public class Sumofevendigitsfromntox {
	    public static int evensum(int n,int x){
	        if(x>n){
	            return 0; 
	        }else{
	            return x+evensum(n,x+2);
	        }
	    }
		public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter value of x:");
		int x=sc.nextInt();
		System.out.println("enter value of n:");
		int n=sc.nextInt();
		int res=evensum(n,x);
		System.out.println("sum of even digits from "+n+" to "+x+ " is:"+res);
		sc.close();
		} 
}
