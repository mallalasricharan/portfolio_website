package javaPSTJ;
class Car {
	        private String model;
	        private double price;
	        private String color;
	        public Car(String m, double p, String c) {
	            model = m;
	            price = p;
	            color = c;
	        }
	        public void displayDetails() {
	            System.out.println("Model: " + model);
	            System.out.println("Price: " + price);                  
	            System.out.println("Color: " + color);
	        }
	        public void applyDiscount(double discountPercent) {
	            double discountAmount = price * discountPercent / 100;
	            price -= discountAmount;
	            System.out.println("Discount of " + discountPercent + "% applied.");
	            System.out.println("New Price: ₹" + price);
	        }
	    }
public class Carshowroom_demo{
	    public static void main(String[] args) {
	        Car car1 = new Car("Hyundai Creta", 1200000, "White");
	        Car car2 = new Car("Tata Nexon", 950000, "Blue");
	        System.out.println("Car Details Before Discount:");
	        car1.displayDetails();
	        car2.displayDetails();
	        car1.applyDiscount(10); 
	        car2.applyDiscount(5);  
	        System.out.println("Car Details After Discount:");
	        car1.displayDetails();
	        car2.displayDetails();
	    }
	}















