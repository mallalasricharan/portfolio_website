package javaPSTJ;
import java.util.Scanner;
public class Jaggedarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc= new Scanner (System.in);
	  System.out.println("Enter row size:");
      int r=sc.nextInt();
      int [][] jagged1=new int [r][];
      for( int i=1;i<r;i++) {
    	  System.out.println("Enter" +(i+1)+ " row - column size:");
    	  int c=sc.nextInt();
    	  jagged1[i]=new int[c];
    	  System.out.println("Enter" +c+ "values :");

    	  for( int j=0;j<jagged1[i].length;j++)
    		  jagged1[i][j]=sc.nextInt();
      }
	  System.out.println("Jagged array is : ");
	  for(int i=0;i<jagged1.length;i++) {
		  for(int j=0;j<jagged1[i].length ;j++) {
			  System.out.print(jagged1[i][j]+" ");
		}
		  System.out.println();
	  }
	  sc.close();
	}

}
