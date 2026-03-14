package javaPSTJ;
import java.util.Scanner; 
public class Traceofamatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the row and column size:");
		int r=sc.nextInt();
		int c=sc.nextInt();
		int [][] matrix=new int[r][c];
		System.out.println("enter the elements of matrix");
		for(int i=0;i<r;i++) {
			for( int j=0;j<c;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		int trace=0;
		for(int i=0;i<r;i++) {
			for( int j=0;j<c;j++) { 
               trace+=matrix[i][i];
	}
}
for(int i=0;i<r;i++) {
	for( int j=0;j<c;j++) {
			System.out.println("trace of a matrix:"+trace);
	}
}
			sc.close();
	}
}
