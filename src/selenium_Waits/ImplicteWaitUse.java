package selenium_Waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicteWaitUse {
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.discoveryplus.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(7000));
		driver.findElement(By.xpath("(//*[text()='Sign In'])[2]")).click();
		
		
//		Duration timeout = driver.manage().timeouts().getImplicitWaitTimeout();
//		System.out.println(timeout);
//		Duration pagetimeout = driver.manage().timeouts().getPageLoadTimeout();
//		System.out.println(pagetimeout);
//		Duration scripttimeout = driver.manage().timeouts().getScriptTimeout();
//		System.out.println(scripttimeout);
		
	}

}
