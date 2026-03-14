package javaPSTJ;
import java.util.Scanner;
public class Insertposition {
    public static void insert(int[] a,int ele,int pos){
        int n =a.length;
        for(int i=n-1;i>=pos;i--){
            a[i]=a[i-1];
        }
        a[pos-1]=ele;
        for(int i:a){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n+1];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int ele=sc.nextInt();
        int pos=sc.nextInt();   
        insert(a,ele,pos);
        sc.close();

    }
}