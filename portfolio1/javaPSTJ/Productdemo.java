package javaPSTJ;
class product{
	private int productid;
	private String name;
	private int quantity;
	private double  cost;
	public void getdetails(int id,String s,int q, double c) {
		productid=id;
		name=s;
		quantity=q;
		cost=c;
	}
	public void printdetails() {
		System.out.println("product id number:"+productid);
		System.out.println("name:"+name);
		System.out.println("quantity:"+quantity);
		System.out.println("cost:"+cost);
	}
}
public class Productdemo {

	public static void main(String[] args) {
		product p=new product();
		p.getdetails(1,"ramesh",54,90);
		p.printdetails();
		System.out.println("=== new student ===");
		product  p1=new product();
		p1.getdetails(2,"raju",1,95);
		p1.printdetails();
	


	}

}

