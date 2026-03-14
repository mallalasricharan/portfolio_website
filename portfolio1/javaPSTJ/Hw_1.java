package javaPSTJ;
 abstract class Evaluation{
	protected String name;
	protected int t_marks;
	Evaluation(String name,int t_marks){
		this.name=name;
		this.t_marks=t_marks;
	}
	 public void display() {
		System.out.println("Name= "+name);
		System.out.println("Marks= "+t_marks);
	}
	 public  abstract  String Computegrade();
}
class UGgrade extends Evaluation{
	UGgrade(String name,int t_marks){
	super(name,t_marks);
	}
	public String Computegrade() {
		if(t_marks>=50) {
			return "Pass";
		}else {
			return "Fail";
		}
	}
}
class PGgrade extends Evaluation{
	PGgrade(String name,int t_marks){
		super(name,t_marks);
	}
	public String Computegrade() {
		if(t_marks>=75) {
			return "Pass";
		}else {
			return "Fail";
		}
	}
}

public class Hw_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		UGgrade Ug=new UGgrade("vamsi",65);
		System.out.println("============FIRST STUDENT================");
		Ug.display();
		System.out.println("Grade= "+Ug.Computegrade());
		System.out.println("-----------------------------------------");
		PGgrade Pg=new PGgrade("ram",85);
		System.out.println("\n============SECOND STUDENT================");
		Pg.display();
		System.out.println("Grade= "+Pg.Computegrade());
		System.out.println("-----------------------------------------");

	}

}
