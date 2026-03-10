package Popups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/delete_customer.php");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.findElement(By.name("cusid")).sendKeys("1234");
		Thread.sleep(1000);
		driver.findElement(By.name("submit")).click();
		Thread.sleep(1000);
		//Switch Selenium focus from main page to alert popup
		//driver.switchTo().alert().accept();
		//Thread.sleep(1000);
		
		//Get text of alert popup
		Alert Alt = driver.switchTo().alert();
		System.out.println(Alt.getText());
		Thread.sleep(1000);
		Alt.dismiss();
			
	}
	
}
