package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		Thread.sleep(1000);
		WebElement day = driver.findElement(By.id("day"));

		Actions actions = new Actions(driver);

		actions.sendKeys(day, Keys.ENTER).perform();
		Thread.sleep(1000);
		actions.sendKeys(day, Keys.ARROW_DOWN).perform();
		Thread.sleep(1000);
		actions.sendKeys(day, Keys.ARROW_DOWN).perform();
		Thread.sleep(1000);
		actions.sendKeys(day, Keys.ARROW_DOWN).perform();

		WebElement month = driver.findElement(By.id("month"));
		actions.sendKeys(month, Keys.ENTER).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();
		Thread.sleep(1000);
		actions.sendKeys(month, Keys.ARROW_UP).perform();

	}

}
