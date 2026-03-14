package javaPSTJ;
interface Calculatorr{
	  static void add(int a, int b) {
	    System.out.println("Sum = :" + (a+b));
	  }
	  static void sub(int a, int b) {
	    System.out.println("Difference = :" + (a-b));
	  }
	  static void mul(int a, int b) {
	    System.out.println("Product =  :" + (a*b));
	  }
	  static void div(int a, int b) {
	    System.out.println("Quotient =  :" + (a/b));
	  }
	  abstract void calculat();
	}
	class ScientificCalculator implements Calculatorr{
	  private String mode;
	  private double lastResult;
	  ScientificCalculator (String m, double r){
	    mode = m;
	    lastResult = r;
	  }
	  public void calculat() {
	    System.out.println("Mode = " + mode);
	    System.out.println("Last Result = " + lastResult);
	    System.out.println("Calculation Successful");
	  }
	}

	class FinancialCalculator implements Calculatorr {
	  private double interestRate;
	  private double principle;
	  private double time;
	  FinancialCalculator (double r, double p, double t){
	    interestRate = r;
	    principle = p;
	    time = t;
	  }
	  public void calculat() {
	    double si = (interestRate*principle*time)*0.01;
	    System.out.println("Simple Interest = " + si);
	  }
	}

	public class Calculator_demo {
	  public static void main(String[] args) {
	    Calculatorr c1 = new ScientificCalculator("Standard", 108.8);
	    Calculatorr c2 = new FinancialCalculator(2, 50000, 2);
	    c1.calculat();
	    System.out.println();
	    c2.calculat();
	  }
	}
