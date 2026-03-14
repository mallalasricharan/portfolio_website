//2. Bank Withdrawal Simulation with InsufficientFundsException
package javaPSTJ;
import java.util.Scanner;
class InsufficientFundsException extends Exception{
 InsufficientFundsException(String msg){
	 super(msg);
 }
}

public class Exception_HW2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter the balance present in the account: ");
		double balance=sc.nextDouble();
		System.out.print("Enter the amount required for withdrawal: ");
		double  amt=sc.nextDouble();
		if(amt>balance)
			throw new InsufficientFundsException("Insufficient Balance(Please enter valid amount)");
		System.out.println("Withdrawl successful");
		System.out.println("\nRemaining Balance: "+(balance-amt));
	}
		catch(InsufficientFundsException e) {
			System.out.println("Error: "+e.getMessage());
		}
		finally {
			sc.close();
			System.out.println("\nprogram  is  closing......");
		}
	}
	

}
