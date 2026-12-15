import java.io.Serializable;
import java.io.*;
//Serializable allows objects of this class to be converted into a stream of bytes
class Student implements Serializable { //public class needs separate file "Student.java" so we use class only
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

 class writeandReadObject {
    public static void main(String[] args) {
        Student s = new Student("Ali", 20);
		//this try syntax is prefered as it closes the stream automatically 
		//when the try block finsihes even if an exception happens
		/*
		instead 
		ObjectOutputStream out = null;
		try {
			out = new ObjectOutputStream(new FileOutputStream("student.dat"));
			out.writeObject(s);
			} finally { if (out != null) out.close();}
		*/
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream("student.dat"))) {

            out.writeObject(s);

        } catch (IOException e) {
            e.printStackTrace();
        }
		//----------------now read your writes----------------
		 try (ObjectInputStream in =
                 new ObjectInputStream(new FileInputStream("student.dat"))) {

            Student rs = (Student) in.readObject();
            System.out.println(rs.name + " " + rs.age);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
		//-------------writting and reading as text ---------------
		 try (BufferedWriter bw =
                 new BufferedWriter(new FileWriter("student.txt",true))) {

            bw.write(s.name + "," + s.age+"\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
		
		try (BufferedReader br =
                 new BufferedReader(new FileReader("student.txt"))) {

            String line = br.readLine();
            String[] data = line.split(",");

            Student ts = new Student(data[0], Integer.parseInt(data[1]));

            System.out.println(ts.name + " " + ts.age);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
 }
