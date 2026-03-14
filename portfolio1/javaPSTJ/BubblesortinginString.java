package javaPSTJ;
import java.util.Scanner;
public class BubblesortinginString {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    String s = sc.nextLine();
    String[]  arr = s.split("#");
    
    for(int i=0;i<arr.length-1;i++) {
      for(int j=0;j<arr.length-1-i;j++) {
        if(arr[j].compareTo(arr[j+1])>0) {
          String temp = arr[j];
          arr[j]=arr[j+1];
          arr[j+1]=temp;
        }
      }
    }
    for(int i=0;i<arr.length;i++) {
      System.out.println("Sorted String : "+arr[i]);
    }
sc.close();
  }

}
