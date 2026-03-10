package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// driver.get("https://vctcpune.com/");
		driver.get("https://demo.guru99.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);

       // click method using action class.

//		WebElement paybutton = driver.findElement(By.xpath("(//a[text()='Pay Now'])[1]"));
//		Actions actions = new Actions(driver);
//	    actions.moveToElement(paybutton).click().build().perform();
//		Thread.sleep(2000);
//		driver.navigate().refresh();

		WebElement seleniumbutton = driver.findElement(By.xpath("(//a[contains(text(),'Selenium')])[1]"));
		Thread.sleep(2000);
		Actions actions = new Actions(driver);
		Thread.sleep(2000);
		// actions.click(seleniumbutton).click().build().perform();
		actions.click(seleniumbutton).perform();
		driver.navigate().refresh();

	}

}
