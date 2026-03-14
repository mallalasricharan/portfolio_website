package javaPSTJ;
class Account{
  protected long acno;
  protected double balance;
  Account(long acno,double balance){
    this.acno=acno;
    this.balance=balance;
  }
  public void display() {
    System.out.println("ACCOUNT NUMBER: "+acno);
    System.out.println("BALANCE: "+balance);
  }
}
class SavingsAccount extends Account{
  private double mbalance;
  protected int i;
  public SavingsAccount(long acno,double balance,double mbalance,int i){
    super(acno,balance);
    this.mbalance=mbalance;
    this.i=i;
  }
  public void display() {
    super.display();
    System.out.println("MINIMUM BALANCE: "+mbalance);
    System.out.println("INTREST RATE: "+i);
  }
}
class intrest extends SavingsAccount{
  private int t;
  intrest(long acno,double balance,double mbalance,int i,int t){
    super(acno,balance,mbalance,i);
    this.t=t;
  }
  public void display() {
    super.display();
    System.out.println("TIME: "+t);
  }
  public double simpleintrest() {
    return (balance*i*t)/100;
  }
}
public class Multipleinhertancehw_1 {

  public static void main(String[] args) {
    intrest i=new intrest(123456787654L,25000,5000,5,6);
    i.display();
    System.out.println("SIMPLE INTREST: "+i.simpleintrest());

  }

}
