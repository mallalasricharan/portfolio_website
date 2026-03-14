package javaPSTJ;
 abstract class Shape
{
protected String colour;
  Shape(String colour)
  {
this. colour=colour;
  }
 public abstract double area();
}
class Circle  extends Shape
{
	protected double radius;
  Circle(String colour,double radius)
  {
    super(colour);
    this.radius=radius;
  }
  public double area()
  {
    return Math.PI*radius*radius;
  }
}
class Triangle extends Shape
{
  protected double height;
  protected double base;
  Triangle(String colour,double height,double base)
  {
    super(colour);
    this.height = height;
    this.base=base;
  }
  public double area()
  {
    return 0.5*base*height;
  }
}
public class Hw_2{

  public static void main(String[] args) {
    Circle  c = new Circle("red",5.0);
    Triangle t=new Triangle("Blue",5.0,5.0);
    System.out.println("Area of Circle : "+c.area());
    System.out.println("Area of Triangle  : "+t.area());
  }

}