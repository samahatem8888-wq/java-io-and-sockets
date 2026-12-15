import java.io.*;
import java.util.Scanner;
public class writeTextToFile {
    public static void main(String[] args) {
        try {

            // --------------------------------------------------------
            System.out.println("---------write raw bytes using FileOutputStream---------------");

            FileOutputStream fos = new FileOutputStream("outtest.txt");
            String data = "Hello World\ncafé\n";

            fos.write(data.getBytes()); // raw byte writing
            fos.close();

            System.out.println("Written using FileOutputStream");

            // --------------------------------------------------------
            System.out.println("---------write using OutputStreamWriter (UTF-8)---------------");

            fos = new FileOutputStream("outtest.txt");
            OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");

            osw.write("Hello World\ncafé\n");
            osw.close(); // also closes FileOutputStream

            System.out.println("Written using OutputStreamWriter");

            // --------------------------------------------------------
            System.out.println("---------write using FileWriter---------------");

            FileWriter fw = new FileWriter("outtest.txt");

            fw.write("Hello World\ncafé\n");

            fw.close();

            System.out.println("Written using FileWriter");

            // --------------------------------------------------------
            System.out.println("---------write line by line using BufferedWriter---------------");

            fos = new FileOutputStream("outtest.txt");
            osw = new OutputStreamWriter(fos, "UTF-8");
            BufferedWriter bw = new BufferedWriter(osw);

            bw.write("Line 1: Hello");
            bw.newLine();
            bw.write("Line 2: café");
            bw.newLine();

            bw.close();

            System.out.println("Written using BufferedWriter");

            // --------------------------------------------------------
            System.out.println("---------or BufferedWriter + FileWriter (simpler)---------------");
			//we can use new FileWriter("output.txt", true); "true = append mode"
            fw = new FileWriter("outtest.txt"); 
            bw = new BufferedWriter(fw);
			
            bw.write("Line A: Hello");
            bw.newLine();
            bw.write("Line B: café");
			bw.newLine();
			// Read from terminal
            Scanner sc = new Scanner(System.in);
			System.out.println("write additional line to the file");
			String line = sc.nextLine();
			bw.write(line);
			
            bw.close();

            System.out.println("Written using BufferedWriter + FileWriter");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
