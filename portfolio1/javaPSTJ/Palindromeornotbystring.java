package javaPSTJ;
import java.util.Scanner;
public class Palindromeornotbystring {
	public static void main(String [] args) {
			Scanner sc=new Scanner(System.in);
			String rev="";
	System.out.println("Enter the value of string:");
	String s=sc.nextLine();
	for(int i=s.length()-1;i>=0; i--) {
		char ch=s.charAt(i);
		rev=rev+ch;
	}
 if(s.equals(rev))
	 System.out.println("Given string is a palindrome");
 else 
	 System.out.print("Given string is  not a palindrome");
	sc.close();
		}
	}

