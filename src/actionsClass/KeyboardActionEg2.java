package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActionEg2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement day = driver.findElement(By.id("day"));
		Actions actions = new Actions(driver);
		Thread.sleep(3000);
		actions.sendKeys(day, Keys.chord(Keys.ENTER,Keys.ARROW_UP,Keys.ARROW_UP,Keys.ARROW_UP)).perform();
		Thread.sleep(3000);
		actions.sendKeys(day, Keys.ENTER).perform();
		
		WebElement name = driver.findElement(By.name("firstname"));
		 String testdata = "ajay";
		 actions.keyDown(Keys.SHIFT).sendKeys(name,testdata).perform();
		 WebElement lastname = driver.findElement(By.name("lastname"));
		 actions.keyUp(Keys.SHIFT).perform();
		 actions.sendKeys(lastname, "mahor").perform();
		 
	}

}
