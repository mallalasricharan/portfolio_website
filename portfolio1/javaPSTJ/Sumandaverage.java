package javaPSTJ;
import java.util.Scanner;
public class Sumandaverage  {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int sum=0;
    double avg=0;
      int n = sc.nextInt();
	        int[] a= new int[n];
	        for (int i = 0; i < n; i++) {
	            a[i] = sc.nextInt();
}
  for (int i = 0; i < n; i++) {
    sum+=a[i];
    avg=sum/n;
  }
  System.out.println(sum);
  System.out.println(avg);
  sc.close();
}
}