package selenium_Waits;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitUse {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://discoveryplus.in/");
		FluentWait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofMillis(4000))
				.pollingEvery(Duration.ofMillis(1000)).ignoring(NoSuchElementException.class);
		fluentWait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//*[text()='Sign In'])[2]")));
		driver.findElement(By.xpath("(//*[text()='Sign In'])[2]")).click();

	}

}
