package javaPSTJ;
class book{
	private int bookid;
	private String title;
	private String author;
	private double price;
	public void getdetails(int id,String t,String a,double p) {
		bookid=id;
		title=t;
		author=a;
		price=p;
	}
	public void printdetails() {
		System.out.println("book id number:"+bookid);
		System.out.println("title:"+title);
		System.out.println("author:"+author);
		System.out.println("price:"+price);
	}
}

public class Bookdemo {

	public static void main(String[] args) {
		book b=new book();
		b.getdetails(1,"ramesh","ECE",90);
		b.printdetails();
		System.out.println("=== new student ===");
		book b1=new book();
		b1.getdetails(2,"raju","CSE",95);
		b1.printdetails();
	


	}

}

