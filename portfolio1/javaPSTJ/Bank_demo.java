package javaPSTJ;
class banksystem{
private long accountnumber;
private double balance;
private double int_rate;
private  String acc_type;
public void setdetails(long acc,double b,double rate,String acctype) {
	accountnumber=acc;
	balance=b;
	int_rate=rate;
	acc_type=acctype;
}
public void deposit(double amt) {
	balance+=amt;
}
public void withdrawl(double amt) {
	if(balance<=amt) {
		balance-=amt;
	}else {
		System.out.println("insufficient balance");
	}
}
	public void calculateinterset() {
		if(acc_type.equals("saving")) {
			balance+=balance*(int_rate*100);
		}else {
			System.out.println("interset is not applicable");
		}
	}

		public void display() {
			System.out.println("Account number: "+accountnumber);
			System.out.println("Balance: "+balance);
			System.out.println("Account type: "+acc_type);
			
		}
	
}


public class Bank_demo {

	public static void main(String[] args) {
		banksystem cust1=new banksystem();
		banksystem cust2=new banksystem();
		banksystem cust3=new banksystem();
		System.out.println("Enter the details of first customers");
		cust1.setdetails(2510030111L,25000,5,"current");
		cust1.withdrawl(15000);
		System.out.println("Details of first customer after withdrawal");
		cust1.display();
		System.out.println("Enter the details of second customers");
		cust2.setdetails(2510030113L,5000,5,"current");
		cust1.deposit(12000);
		cust2.display();
		System.out.println("Enter the details of third  customers");
		cust3.setdetails(2510030115L,15000,5,"saving");
		cust3.calculateinterset();
		cust3.display();
	}

}
