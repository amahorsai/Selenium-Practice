package selenium_Waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreadUse {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.discoveryplus.in/");
		Thread.sleep(6000);//static wait
		
		driver.findElement(By.xpath("(//*[text()='Sign In'])[2]")).click();
		

	}

}
