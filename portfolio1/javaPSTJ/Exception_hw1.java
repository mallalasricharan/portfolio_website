package javaPSTJ;

import java.util.Scanner;

class MarksValidationException extends Exception{
	MarksValidationException(String msg){
	super(msg);	
	}
	}
public class Exception_hw1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter the value of marks");
			int marks=sc.nextInt();
			if(marks<0||marks>100)
				throw new MarksValidationException("invalid data(marks)");
			System.out.println("marks "+marks+" is valid");
		}
		catch (MarksValidationException e) {
			System.out.println("Error: "+e.getMessage());
		}
finally {	
	sc.close();
	System.out.println("program is closing........");
}
	}

}
