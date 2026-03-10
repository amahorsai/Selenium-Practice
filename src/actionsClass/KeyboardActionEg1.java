package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActionEg1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		driver.manage().window().maximize();
		
		WebElement day = driver.findElement(By.id("day"));
		Actions actions = new Actions(driver);
		Thread.sleep(2000);
		actions.sendKeys(day, Keys.chord(Keys.ENTER,Keys.ARROW_UP,Keys.ARROW_UP,Keys.ARROW_UP,Keys.ARROW_UP)).perform();
		actions.sendKeys(day, Keys.ENTER).perform();
		
		WebElement firstName = driver.findElement(By.name("firstname"));
		String testdata = "ajay";
		actions.keyDown(Keys.SHIFT).sendKeys(firstName, testdata).perform();
		Thread.sleep(2000);
		WebElement lastName = driver.findElement(By.name("lastname"));
		actions.keyUp(Keys.SHIFT).perform();
		actions.sendKeys(lastName, "mahor").perform();
		
		
		
	}

}
