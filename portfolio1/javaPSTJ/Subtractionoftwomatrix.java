package javaPSTJ;

import java.util.Scanner;

public class Subtractionoftwomatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    Scanner sc =new Scanner(System.in);
	    System.out.println("Enter row size and column size of matrix A");
	    int r=sc.nextInt();
	    int c=sc.nextInt();
	    System.out.println("Enter row size and column size of matrix B");
	    int r1=sc.nextInt();
	    int c1=sc.nextInt();
	    
	    if(r==r1 && c==c1) {
	      int[][] A=new int[r][c];
	      int[][] B=new int[r1][c1];
	      System.out.println("Enter value of Matrix A");
	      for(int i=0;i<r;i++) {
	        for(int j=0;j<c;j++) {
	          A[i][j]=sc.nextInt();
	      }
	      }
	    int[][] sub=new int[r][c];
	    System.out.println("Enter value of Matrix B");
 	    for(int i=0;i<r1;i++) {
	      for(int j=0;j<c1;j++) {
	        B[i][j]=sc.nextInt();
	    }
	  }
	    for(int i=0;i<r1;i++) {
	      for(int j=0;j<c1;j++) {
	        sub[i][j]=A[i][j]-B[i][j];
	      }
	    }
	    System.out.println("The resultant matrix is: ");
	    for(int i=0;i<r1;i++) {
	      for(int j=0;j<c1;j++) {
	        System.out.print(sub[i][j]+"  ");
	      }
	      System.out.println("");
	    }
	  }
	    else {
	      System.out.println("Matrix subtraction not possible");
	    }
sc.close();
	}
	}


	