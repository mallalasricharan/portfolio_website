package javaPSTJ;
import java.util.Scanner;
public class Second {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int secondsmallest=0;
    int secondlargest=0;
    int n=sc.nextInt();
    int [] a=new int[n];
    for(int i=0;i<n;i++){
a[i]=sc.nextInt();
    }
    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-i;j++){
             secondlargest=a[n-2];
             secondsmallest=a[i];
        }
}
System.out.println(secondlargest);
System.out.println(secondsmallest);
sc.close();
    }
}