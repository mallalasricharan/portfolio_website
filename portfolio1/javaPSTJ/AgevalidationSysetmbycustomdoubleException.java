package javaPSTJ;
import java.util.Scanner;
class InvalidAgeException extends Exception{
	InvalidAgeException(String msg){
		super(msg);
	}
}
class AgeLimitException extends Exception{
	AgeLimitException(String msg){
		super(msg);
	}
}
public class AgevalidationSysetmbycustomdoubleException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
try {
	System.out.println("Enter the value of Age: ");
	int age=sc.nextInt();
	if(age<0)
		throw new  InvalidAgeException("You are not Born yet ,come back after delivery");
	if(age>100)
		throw new AgeLimitException ("Exceeds human limit,Are you ASHWATHAMA");
	System.out.print("Age "+age+" is valid");
}
catch( InvalidAgeException e)
{
	System.out.println("Error: "+e.getMessage());
	}
catch( AgeLimitException e)
{
	System.out.println("Error: "+e.getMessage());
	}
finally {
	sc.close();
	System.out.print("program is closing");
}
}

}
