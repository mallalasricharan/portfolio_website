package javaPSTJ;
class Employee{
	protected String name;
	protected int id;
	Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	public void display() {
		System.out.println("Employee name= "+name);
		System.out.println("Employee Id= "+id);
	}
}
class Manager extends Employee{
	protected int teamsize;
	Manager(String name,int id,int  teamsize){
		super(name,id);
		this.teamsize=teamsize;
	}
	public void assign() {
		System.out.println("\n================MANAGER DETAILS==============");
		super.display();
		System.out.print("Team size= "+teamsize);
		System.out.println("\n"+name+" of id number "+id+" assigned task to a team  of "+teamsize+" members");
		System.out.println("\n----------------------------------------------");
	}
}
class Developer extends Employee{
	protected String  program;
	Developer (String name,int id, String program){
		super(name,id);
		this.program=program;
	}
	public void write() {
		System.out.println("\n========================DEVELOPER DETAILS====================");
		super.display();
		System.out.print("program language="+program);
		System.out.println("\n"+name+" of id number "+id+" writing code in "+program);
		System.out.println("\n-------------------------------------------------------------");
	}
}
class Intern  extends Employee{
	protected int hours;
Intern(String name,int id,int hours){
		super(name,id);
		this.hours=hours;
	}
	public void hourstrain() {
		System.out.println("\n=================INTERN DETAILS========================");
		super.display();
		System.out.println("Trianing hours= "+hours);
		System.out.println(name+" of id number "+id+" attended the training for "+hours+" hours");
		System.out.println("--------------------------------------------------------");
	}
}
public class HeritcaleinhertanceEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager m=new Manager("vamsi",241,5);
		Developer d= new Developer("Arun",246," java");
		Intern I=new Intern("prithivi",248,20);
		m.assign();
		d.write();
		I.hourstrain();

	}

}
