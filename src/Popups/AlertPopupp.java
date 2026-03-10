package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AlertPopupp {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		options.addArguments("--start-maximized");
		//options.addArguments("--headless=new");
		options.addArguments("--window-size=1020,1080");
		WebDriver driver =new ChromeDriver(options);
		
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		//driver.manage().window().maximize();
		driver.findElement(By.name("cusid")).sendKeys("1234");
		Thread.sleep(1000);
		driver.findElement(By.name("submit")).click();
		
		driver.switchTo().alert().accept();
	    Thread.sleep(2000);
	    String text = driver.switchTo().alert().getText();
	    System.out.println(text);
	    driver.switchTo().alert().accept();
	    
		
		
		
		
	}

}
