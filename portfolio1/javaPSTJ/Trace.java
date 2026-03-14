package javaPSTJ;
import java.util.Scanner;
public class Trace { 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
  int r=sc.nextInt();
  int c=sc.nextInt();
  int [][]arr=new int[r][c];
  for(int i=0;i<r;i++) {
	  for(int j=0;j<c;j++) {
		  arr[i][j]=sc.nextInt();
	  }
  }
  if (r != c) {
     System.out.println("Trace is not possible (matrix is not square).");
  } else {
      int trace = 0;
      for (int i = 0; i < r; i++) {
          trace += arr[i][i]; 
      }
      System.out.println("Trace of the matrix: " + trace);
  }

  sc.close();
}
}











