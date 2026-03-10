package SeleniumCode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorcssSelector {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
		 driver.manage().window().maximize();
		 
		 //cssSelector tagname with id 
		 driver.findElement(By.cssSelector("input#name")).sendKeys("Ajay");
		 //cssSelector tagname with attributename and attribute value
		 driver.findElement(By.cssSelector("input[name=email]")).sendKeys("ajaymahor5896@gmail.com");
		 
	}

}
