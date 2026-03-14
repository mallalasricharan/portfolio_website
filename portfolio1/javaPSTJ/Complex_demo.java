package javaPSTJ;
class complex {
  private int real;
  private int imagin;
  public void getcomplex(int r,int  i)
  {
    real=r;
    imagin=i;
  }
    public complex addition(complex c1,complex c2)
    {
      complex c3=new complex();
      this.real=c1.real+c2.real;
      this.imagin=c1.imagin+c2.imagin;
      return c3;
    
  }
    public complex  subtraction(complex c1,complex c2)
    {
      complex c4=new complex();
      this.real=c1.real-c2.real;
      this.imagin=c1.imagin-c2.imagin;
      return c4;
    }
    public void display() {
      System.out.println(real +" + "  +imagin+"i");
    }
}
public class Complex_demo {

  public static void main(String[] args) {
     complex c1=new complex();
     complex c2=new complex();
     complex c3=new complex();
     complex c4=new complex();
     c1.getcomplex(3, 5);
     c2.getcomplex(6,2);
     System.out.println( "complex number1:");
     c1.display();
     System.out.println( "complex number2:");
     c2.display();
     c3.addition(c1,c2);
     System.out.println( "addition :");
     c3.display();
     c4.subtraction(c1,c2);
     System.out.println( "subtraction:");
     c4.display();
      
  }

}