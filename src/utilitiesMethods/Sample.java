package utilitiesMethods;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Sample {
	
	public static void main(String[] args) throws IOException {
		//this example is to read data from properties file
		Properties properties = new Properties();
		FileInputStream myfile = new FileInputStream("C:\\Users\\dell\\eclipse-workspace\\SeleniumPractice\\testProject.properties");
		properties.load(myfile);
		String data = properties.getProperty("devUrl");
		System.out.println(data);
		
		System.out.println(properties.getProperty("devUserName"));
		System.out.println(properties.getProperty("devPassword"));
		
		
		
	}
	
	
}
