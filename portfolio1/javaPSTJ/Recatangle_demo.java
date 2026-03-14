package javaPSTJ;
import java.util.Scanner;

class Rectangle{
    private double length;
    private double breadth;
    public void getdetails( double l,double b){
length=l;
breadth=b;
    }
    public double area(){
        return length*breadth;
    }
    public double perimeter(){
        return 2*(length+breadth);
    }
    public void dispaly(){
        System.out.println("length"+length);
        System.out.println("bradth"+breadth);
    }
}
public class Recatangle_demo {
    public static void main(String[] args) {
        Rectangle R1=new Rectangle();
        Scanner sc=new Scanner(System.in);
        double l=sc.nextDouble();
        double b=sc.nextDouble();
        R1.getdetails(l,b);
        R1.dispaly();
        System.out.println(" area="+R1.area());
        System.out.println("permeter="+R1.perimeter());
        sc.close();
    }
}

