package javaPSTJ;
import java.util.Scanner;
public class PowerofxandybyRECURSION {
	public static int power (int x,int y) {
		if(y==0) {
			return 1;
		}else {
			return x*power(x,y-1);
			
		}
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner (System.in);
		System.out.println("enter the vlaue of x and y :");
		int x=sc.nextInt();
        int y=sc.nextInt();
        int result=power(x,y);
        System.out.println("power of " +x+ " and "+y+ " is "+result);
        sc.close();
	}

}
 