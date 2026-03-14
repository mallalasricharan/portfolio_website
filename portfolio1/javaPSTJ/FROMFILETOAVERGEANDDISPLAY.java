package javaPSTJ;
import java.util.Scanner;
import java.io.FileReader;
import java.io.FileWriter;
public class FROMFILETOAVERGEANDDISPLAY {
	public static void main(String[] args) throws Exception {
		// write number to file
		FileWriter fw=new FileWriter("c:\\sample\\number1.t`t xt");
		fw.write("10 20 30 40");
		fw.close();
		//Read numbers and calculate average
Scanner sc=new Scanner(new FileReader("c:\\sample\\number1.txt"));
int sum=0;
int count=0;

while(sc.hasNextInt()) {
	sum+=sc.nextInt();
	count++;
}

sc.close();

System.out.println("Average= "+sum/count);
}

}
