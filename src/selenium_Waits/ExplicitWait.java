package selenium_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.discoveryplus.in/");
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofMillis(5000));
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[text()='Sign In'])[2]")));
//		driver.findElement(By.xpath("(//*[text()='Sign In'])[2]")).click();
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofMillis(5000));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[text()='Sign In'])[2]")));
		driver.findElement(By.xpath("(//*[text()='Sign In'])[2]")).click();

	}

}
