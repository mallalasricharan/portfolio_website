package javaPSTJ;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Filewriter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the filename to write: ");
            String filename = sc.nextLine();

            FileWriter fw = new FileWriter(filename); // Creates/overwrites file

            System.out.println("Enter text to write into the file:");
            String text = sc.nextLine();

            fw.write(text);  // Write text into the file
            fw.close();      // Close the file

            System.out.println("Data successfully written to " + filename                           );

        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
