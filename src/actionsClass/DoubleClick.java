package actionsClass;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		//doubleClick using action class--->
		WebElement doubleClickButton = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		Actions actions = new Actions(driver);
		//actions.moveToElement(doubleClickButton).doubleClick().build().perform();
		Thread.sleep(5000);
		actions.doubleClick(doubleClickButton).perform();
		Thread.sleep(2000);	
		//Handle the Alert PopUp
		driver.switchTo().alert().accept();

	  
	}

}
