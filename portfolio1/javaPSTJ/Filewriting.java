package javaPSTJ;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class Filewriting {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		FileWriter fr=null;
		try {
			fr=new FileWriter("c:\\sample\\java1.txt");
								String str=sc.nextLine();
			fr.write(str);
			System.out.println("File is written successfully");
		}
catch(IOException e) {
	System.out.println("Error:");
	e.printStackTrace();
}
		finally {
			try {
				if(fr!=null)
					fr.close();
				sc.close();
			}
			catch(IOException e) {
				System.out.println("Error: "+e.getMessage());
			}
		}
	}

}
