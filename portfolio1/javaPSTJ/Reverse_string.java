package javaPSTJ;
import java.util.Scanner;
public class Reverse_string {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String rev="";
System.out.println("Enter the value of string:");
String s=sc.nextLine();
for(int i=s.length()-1;i>=0; i--) {
	char ch=s.charAt(i);
	rev=rev+ch;
}
System.out.println(rev);

sc.close();
	}

}

