package javaPSTJ;
class gst{
	static double  gst=0.18;
	public  static double t(int price) {
	double  total=(price+(price*gst));
	return total;
                
	}
}

public class CalculateGST {
	public static void main(String [] args) {
		int price=12;
		System.out.println("final price: "+gst.t(price));
	}

}
