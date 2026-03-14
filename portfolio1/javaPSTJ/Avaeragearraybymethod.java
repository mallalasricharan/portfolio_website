package javaPSTJ;

import java.util.Scanner;

public class Avaeragearraybymethod {
	static float average(int []arr)
	{
float avg=0;
int sum=0;

for(int i=0;i<arr.length;i++) 
	sum+=arr[i];
	avg=sum/arr.length;
	return avg;
}
public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int []arr=new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
	float result = average(arr);
	System.out.print("average ="+result);
	sc.close();
}
	
}
