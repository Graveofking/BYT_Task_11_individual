package ex4;

import java.io.*;


public class Client3 {
//Move Method
	public static void display(Writer out, Person person) throws IOException {
		out.write(person.formatLastFirstMiddle());
	}
}

