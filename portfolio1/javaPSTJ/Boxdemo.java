package javaPSTJ;
class Box 
{
    private double length;
    private double width;
    private double height;
    Box()  //default constructor
{
           length =10;
           width=20;
           height=15;
}
Box(double l,double w,double h) //parameter constructor
{
    length=l;
    width=w;
    height=h;
}
Box(Box b)
{
    length=b.length;
    width=b.width;
    height=b.height;
}
public double volume()
{
    double vol=(length*width*height);
     return vol;
}

}

public class Boxdemo {

	public static void main(String[] args) {
		Box b1=new Box();
		Box b2=new Box(20,12,34);
		Box b3=new Box(b1);
		System.out.println("BOX-1 VOLUME: "+b1.volume());
		System.out.println("BOX-2 VOLUME: "+b2.volume());
		System.out.println("BOX-3 VOLUME: "+b3.volume());
	}

}
