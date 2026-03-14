package javaPSTJ;
class Car1{
	private String carno;
	private String model;
	private int distance;
	static int  milage;
	Car1(String carno,String model,int  distance)
	{
		this.carno=carno;
		this.model=model;
		this.distance=distance;
	}
public static int  fuel(Car1 c) {
	milage=20;
	return (c.distance/milage);
}
public void display() {
	System.out.println("Car number: "+carno);
	System.out.println("Car model: "+model);
	System.out.println("Car travelled distance :"+distance);
}
}
public class Car_demo {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car1 c1=new Car1("TS34EU0974","CREATA",1400);
		c1.display();
		System.out.println(" milage given by car is(liters) :"+Car1.fuel(c1));
		System.out.print("----------------------------------------------------\n");
		Car1 c2=new Car1("TS56JK7684","ALTO",1800);
		c1.display();
		System.out.println(" milage given by car is(liters) :"+Car1.fuel(c2));

	}

}
