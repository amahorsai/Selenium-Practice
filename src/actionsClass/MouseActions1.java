package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//click method using actions class
		WebElement seleniumButton = driver.findElement(By.xpath("(//a[@data-toggle='dropdown'])[1]"));
		Actions actions = new Actions(driver);
//		actions.moveToElement(seleniumButton).click().build().perform();
//		Thread.sleep(2000);
//		driver.navigate().refresh();
		
		actions.click(seleniumButton).perform();
		Thread.sleep(2000);
		driver.navigate().refresh();
	
	}

}
