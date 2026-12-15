import java.io.*;

public class readfileSeqChar{
    public static void main(String[] args) {
        try {
			//FileInputStream just copy raw data
			FileInputStream fr= new FileInputStream("test.txt"); 
            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char)c);
            }
			//can't read "café" perfectly
			fr.close();
			System.out.println("");
			//------------------------------------------------------------------------
			System.out.println("---------what is the difference---------------");
			//This converts bytes → characters properly.
			fr= new FileInputStream("test.txt");
			InputStreamReader isr = new InputStreamReader(fr, "UTF-8");
			while ((c = isr.read()) != -1) {
                System.out.print((char)c);
            }
			isr.close();
			System.out.println("");
			//------------------------------------------------------------------------
			System.out.println("---------or we can use 2X1 \"FileReader\"---------------");
			FileReader fr2= new FileReader("test.txt");//FileReader understand text
            while ((c = fr2.read()) != -1) {
                System.out.print((char)c);
            }
			System.out.println("");
			//-----------------------now to read line by line------------------------------
			System.out.println("---------read lines---------------");
			//fast reading, add more efficiency, and allows reading lines
			fr= new FileInputStream("test.txt");
			isr = new InputStreamReader(fr, "UTF-8");
			BufferedReader br = new BufferedReader(isr);
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
			System.out.println("");
			//------------------------------------------------------------------------
			System.out.println("---------or we can use 2X1 \"FileReader\"---------------");
			fr2= new FileReader("test.txt");
			br = new BufferedReader(fr2);
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
