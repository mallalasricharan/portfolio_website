package javaPSTJ;
import java.util.Scanner;
public class Gradebymethods {
static String grade(int marks) {
	//String A,B,C,FAIL;
	if(marks>=70&&marks<100)
		return "A";
	else if(marks>=60 && marks<=69)
	return "B";
	else if(marks>=50&&marks<=59)
	return "C";
	else
		return "FAIL";
}
public static void main(String[]args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter the marks");
	int marks=sc.nextInt();
	String result=grade(marks);
	System.out.println(" GRADE="+result);
	sc.close();
}
}
