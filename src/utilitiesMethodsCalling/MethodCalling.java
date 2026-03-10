package utilitiesMethodsCalling;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import utilitiesMethods.CommonMethods;

public class MethodCalling {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get(CommonMethods.readDataFromExcel("SelfInfo", 6, 0));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		
		// Calling static CommonMethods in this class===classname.methodname;

		// ScrollIntoView
//		WebElement help = driver.findElement(By.xpath("//div[contains(text(),'help you')]"));
//		CommonMethods.scrollIntoView(driver, help);
//		Thread.sleep(2000);
		// EmplicitlyWait
		WebElement mobilefeild = driver.findElement(By.xpath("//span[text()='Mobile Recharge']"));
		CommonMethods.waitForElementExplicitly(driver, mobilefeild, 5000);
		mobilefeild.click();
		// Screenshot
		CommonMethods.getScreenshot(driver, "PAYTM");

	}

}
