package test;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utilitiesMethods.CommonMethods;

public class FB {
	
	static WebDriver driver=null;
	
	public static void main(String[] args) throws IOException {
		
		String browserName = CommonMethods.readDataFromPropertiesFile("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
			 driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			 driver = new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			 driver = new EdgeDriver();
		}
		
		
		
		driver.manage().window().maximize();
		driver.get(CommonMethods.readDataFromPropertiesFile("url"));
		
	}

}
