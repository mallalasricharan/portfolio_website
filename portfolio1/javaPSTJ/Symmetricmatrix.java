
package javaPSTJ;
import java.util.Scanner;  
public class Symmetricmatrix {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter row  and column size");
		int r=sc.nextInt();
		int c=sc.nextInt();
		System.out.println("enter value of matrix A");
			int [][]A=new int[r][c];
			for(int i=0;i<r;i++) {
				for(int j=0;j<c;j++) {
					A[i][j]=sc.nextInt();
				}
			}
			boolean status=true;
			for(int i=0;i<r;i++) {
				for(int j=0;j<c;j++) {
					if(A[i][j]!=A[j][i]) {
						status=false;
						break;
					}
				}
			if(!status)
				break;
	}
	if(status)
		System.out.println("symmetric matrix");
	else
		System.out.println("not a symmetric matrix");
	sc.close();
	}
}
