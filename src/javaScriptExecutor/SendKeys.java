package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeys {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	
//	WebElement textfield = driver.findElement(By.id("email"));
//	JavascriptExecutor js = (JavascriptExecutor)driver;
//	js.executeScript("arguments[0].value='ajaymahor5896@gmail.com'",textfield);
	
	WebElement textfield = driver.findElement(By.id("email"));
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].value='ajaymahor5896@gmail.com'",textfield);
	
	
	}

}
