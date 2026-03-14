package javaPSTJ;
import java.util.Scanner;
public class Areaandperimeter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//import java.util.Scanner;
		
		    //public static void main(String[] args) {
		        Scanner sc=new Scanner(System.in);
		        int radius=sc.nextInt();
		           double area = 3.14 * radius * radius;
		        double perimeter = 2 * 3.14* radius;
		        System.out.println("area="+area);
		        System.out.println("perimeter="+perimeter);
		        sc.close();
		    }
		}
	
