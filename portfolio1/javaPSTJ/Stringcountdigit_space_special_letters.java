package javaPSTJ;
import java.util.Scanner;
public class Stringcountdigit_space_special_letters {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int ccount=0;
		int dcount=0;
		int scount=0;
		int spcount=0;
System.out.println("Enter the value of string:");
String s=sc.nextLine();
for(int i=0;i<s.length();i++) {
	char ch=s.charAt(i);
	if(ch>='a' && ch<='z' || ch>='A'&& ch<='Z') 
		ccount++;
	else if(ch>='0'&&ch<='9')
		dcount++;
	else if(ch==' ')
	scount++;
	else
		spcount++;
}
System.out.println(ccount);
System.out.println(dcount);
System.out.println(scount);
System.out.println(spcount);
sc.close();
	}

}
