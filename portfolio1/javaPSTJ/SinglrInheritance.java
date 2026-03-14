package javaPSTJ;
class vehicle5{
	String brand;
	double price;
	vehicle5(String brand,double price){
		this.brand=brand;
		this.price=price;
	}
	public void display() {
		System.out.println("brand= "+brand);
		System.out.println("price= "+price);
	}
}
class Car3 extends vehicle5{
	int milage;
	String fueltype;
	Car3(String brand,double price,int milage,String fueltype)
	{
		super(brand,price);
		this.milage=milage;
		this.fueltype=fueltype;
	}
	public void display() {
		super.display();
		System.out.println("milage= "+milage);
		System.out.println("fueltype= "+fueltype);
	}
}
public class SinglrInheritance {
	public static void main(String[] args) {
		vehicle5 v= new vehicle5("TATA",1500000.00);
		v.display();
		Car3 c= new Car3("TATA",1500000.00,15,"petrol");
		c.display();
	}

}
