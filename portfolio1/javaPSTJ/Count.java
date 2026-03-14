package javaPSTJ;
import java.util.Scanner;
public class Count  {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    int count=0;
    int n=sc.nextInt();
    int [] a=new int[n];
    for(int i=0;i<n;i++) {
      a[i]=sc.nextInt();
    }
int x=sc.nextInt();
for(int i=0;i<n;i++) {
	if(a[i]==x) {
		count++;
	}
}
	System.out.println("count ="+count);
sc.close();
}
}