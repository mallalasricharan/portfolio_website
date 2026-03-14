package javaPSTJ;
import java.util.Scanner;
public class DELETINGOFELEMENT {
	   public static void delete(int[] a, int pos) {
	        int n = a.length;
	        for (int i = pos - 1; i < n - 1; i++) {
	            a[i] = a[i + 1];
	        }
	        for (int i = 0; i < n - 1; i++) {
	            System.out.print(a[i] + " ");
	        }
	    }
	    public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        int n=sc.nextInt();
	        int [] a=new int [n];
	        for (int i=0;i<n;i++){
	            a[i]=sc.nextInt();
	        }
	        int pos=sc.nextInt();
	        delete(a,pos);
	        sc.close();
	    }

}


