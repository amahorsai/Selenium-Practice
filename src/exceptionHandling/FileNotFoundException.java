package exceptionHandling;

import java.io.FileInputStream;

public class FileNotFoundException {
	public static void main(String[] args) throws java.io.FileNotFoundException, InterruptedException {
		FileInputStream file = new FileInputStream("");
		System.out.println(file);
		
		//Show the java.io.FileNotFoundException because File path is wrong,file path is empty.file path is not correct.
		
		Thread.sleep(0000);
		//Show the InterruptedException.
		
		
		
	}

}
