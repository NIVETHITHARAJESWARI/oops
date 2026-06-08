package filehand;
import java.io.*;
public class fwrite {

	public static void main(String[] args) throws IOException {
		FileWriter f=new FileWriter( "C:\\Users\\nivet\\eclipse-workspace\\oops\\src\\filehand\\data.txt",true);
		f.write("Welcome to technical training");
		f.write("hi hello");
		f.close();
		

	}

}
