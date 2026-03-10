package exceptionHandling;


import java.io.FileNotFoundException;

public class NullPointerException {
	public static void main(String[] args) throws FileNotFoundException {

	//	String a = null;
	//	System.out.println(a.length());
	//	show the java.lang.NullPointerException beacuse string is null.

//		String a="test";
//		System.out.println(a.charAt(10));
//		show the java.lang.StringIndexOutOfBoundsException because test word length only 4 and we have give the index 10.
		
//		System.out.println(10/2);//5
//		System.out.println(10/0);//java.lang.ArithmeticException / by zero
		
		String a="ABCD";
		try {
			System.out.println(a.length());
			
		} catch (NullPointerException e) {
			// TODO: handle exceptio
			n
		}
		
		
		
	}
}
