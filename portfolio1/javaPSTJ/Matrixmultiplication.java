package javaPSTJ;
import java.util.Scanner;
public class Matrixmultiplication {
public static void main(String [] args) {
	Scanner sc=new Scanner(System.in);
    System.out.println("enter size of rows and columns of A");
    int r1=sc.nextInt();
    int c1=sc.nextInt();
    System.out.println("enter size of rows and columns of B");
    int r2=sc.nextInt();
    int c2=sc.nextInt();
    if(c1!=r2)
      System.out.println("multiplication is not possible");
    int [][]A=new int[r1][c1];
    int [][]B=new int[r2][c2];
    int [][]res=new int[r1][c2];
    System.out.println("input matrix A values");
    for(int i=0;i<r1;i++)
    {
      for(int j=0;j<c1;j++)
      {
        A[i][j]=sc.nextInt();
      }
    }  
    System.out.println("input matrix B values");
    for(int i=0;i<r2;i++)
    {
      for(int j=0;j<c2;j++)
      {
        B[i][j]=sc.nextInt();
      }
    } for(int i=0;i<r1;i++)
    {
      for(int j=0;j<c2;j++)
      {
        res[i][j]=0;
        for(int k=0;k<c1;k++)
        {
          res[i][j]+=A[i][k]*B[k][j];
        }
      }
        
    }     for(int i=0;i<r1;i++)
    {
      for(int j=0;j<c2;j++)
      {
        System.out.print(res[i][j] + " ");
      }
      System.out.println();
    }sc.close();

  }

}

	