package javaPSTJ; 
import java.util.Scanner;
public class Linearsearchelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      int pos=-1;
     int n=sc.nextInt();
     int []arr=new int[n];
     for(int i=0;i<n;i++) {
    	 arr[i]=sc.nextInt();
     }
     int x=sc.nextInt();
     boolean found= false;
     for(int i=0;i<n;i++) {
    	 if(arr[i]==x) {
    		 found=true;
    		 pos=i+1;
    		 break;
    	 }
     }
     if(found) {
    	 System.out.println("element "  +x+  " is found in postion"+pos);
     }else {
    	 System.out.println("element "  +x+  " is not found");
     }
     sc.close(); 
	}

}
 