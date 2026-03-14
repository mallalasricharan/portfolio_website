package javaPSTJ;
class ATM1{
	public static String pincheck(int pin) {
		if(pin>=1000 && pin<9999) 
			return "valid";
			else
				return"invalid";
		
	}
	
}
public class ATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int pin=1234;
		int pin1=12346;
		System.out.println("pin entered is"+ATM1.pincheck(pin));
		System.out.println("pin entered is"+ATM1.pincheck(pin1));

	}

}

