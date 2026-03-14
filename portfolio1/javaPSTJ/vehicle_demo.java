package javaPSTJ;
class vehicle1{
	private String model;
	private  double roadp;
	static double btax;
	static double ctax;
	vehicle1(String model,double roadp) {
		this.model=model;
		this.roadp=roadp;
	}
	public static double finalprice(vehicle1 v) {
		btax=0.7;
		ctax=0.17;
		if(v.model.equalsIgnoreCase("bike")) 
			return (v.roadp+(v.roadp*btax));
			 else 
				 return (v.roadp+(v.roadp*ctax));
			 }
		public void display() {
			System.out.println("model: "+model);
			System.out.println("roadprice: "+roadp);	
		}
	}
public class vehicle_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		vehicle1 v1=new vehicle1("car",15000000.00);
		v1.display();
		System.out.println("Final price:"+vehicle1.finalprice(v1));
		System.out.println("----------------------------------------");
		vehicle1 v2=new vehicle1("bike",50000.00);
		v2.display();
		System.out.print("Final price: "+vehicle1.finalprice(v2));

	}

}
