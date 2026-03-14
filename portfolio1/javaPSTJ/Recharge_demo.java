package javaPSTJ;
class Recharge{
  private String name;
  static double JIO;
  static double AIRTEL;
  static double VI;
  static double BSNL;
  Recharge(String name){
    this.name=name;
  }
  public static double recharge(Recharge r) {
    JIO=149;
    AIRTEL=155;
    VI=149;
    BSNL=187;
    if(r.name.equalsIgnoreCase("JIO "))
      return JIO;
    else if(r.name.equalsIgnoreCase("AIRTEL"))
      return AIRTEL;
    else if(r.name.equalsIgnoreCase("VI"))
      return VI;
    else
      return BSNL;
  }
  public void display() {
    System.out.println("your monthly recharge company =  " +name);
  }
}
public class Recharge_demo {

  public static void main(String[] args) {
    // TODO Auto-generated method stub
    Recharge r1=new Recharge("AIRTEL");
    r1.display();
    System.out.println("recharge money done  " +Recharge.recharge(r1));
    Recharge r2=new Recharge("JIO");
    r2.display();
    System.out.println("recharge money done : " +Recharge.recharge(r2));

  }

}