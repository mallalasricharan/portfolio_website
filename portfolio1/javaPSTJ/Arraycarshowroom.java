package javaPSTJ;
import java.util.Scanner;
class Carshowroom{
	private String model;
	private String company;
	private double price;
	Carshowroom(String model,String company,double price){
		this.model=model;
		this.company=company;
		this.price=price;
	}
	public void display() {
		System.out.println("car model= "+model);
		System.out.println("car company= "+company);
		System.out.println("car price= "+price);
		System.out.println("-----------------------------------------------");
	}
	}
public class Arraycarshowroom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of car: ");
		int n=sc.nextInt();
		Carshowroom [] c= new Carshowroom[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the car model of car "+(i+1)+" :");
			String model=sc.next();
			System.out.println("Enter the car company of car "+(i+1)+" :");
			String company=sc.next();
			System.out.println("Enter the car price of car "+(i+1)+" :");
			double price=sc.nextDouble();
			c[i]=new Carshowroom(model,company,price);
		}
		for(int i=0;i<n;i++) {
			System.out.println("\n=============== CAR "+(i+1)+" DETAILS==================");
			c[i].display();
		}
sc.close();
	}

}
