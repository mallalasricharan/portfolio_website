package javaPSTJ;
class Bank1{
  private String name;
  private String actype;
  private long acnumber;
  private double principle;
  private int time;
  static double Sintrest;
  static double Cintrest;
  Bank1(String name,String actype, long acnumber, double principle, int time)
  {
    this.name = name;
    this.actype = actype;
    this.acnumber =acnumber;
    this.principle = principle;
    this.time = time;
  }
  public static double Getintrest(Bank1 b)
  {
    Sintrest = 0.14;
    Cintrest = 0.12;
    if(b.actype.equalsIgnoreCase("savings"))
      return ((b.principle * (b.time * Sintrest))/100.0);
    else
      return ((b.principle *( b.time * Cintrest))/100.0);
    
  }
  public void display_details()
  {
    System.out.println("NAME: " +name);
    System.out.println("ACCOUNT TYPE: " +actype);
    System.out.println("ACCOUNT NUMBER: " +acnumber);
    System.out.println("PRINCIPLE: " +principle);
    System.out.println("TIME: " +time);
  }
}
public class Interest_demo {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Bank1 b1 = new Bank1("aaa","savings",12345L,120000.0,3);
    Bank1 b2 = new Bank1("bbb","current",12375L,145000.0,5);
    b1.display_details();
    System.out.println("Total payable amount = "+Bank1.Getintrest(b1));
    b2.display_details();
    System.out.println("Total payable amount = "+Bank1.Getintrest(b2));
    
    
  }

}