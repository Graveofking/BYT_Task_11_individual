package ex4;

import java.io.*;

public class Client1 {
//Move method
	public static void printPerson(Writer out, Person person) throws IOException {
		out.write(person.formatFirstMiddleLast());
	}

}
