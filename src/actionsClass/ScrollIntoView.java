package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollIntoView {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://webflow.com/made-in-webflow/vertical-scroll");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement careers = driver.findElement(By.xpath("(//a[text()='Careers'])[1]"));
		Actions actions = new Actions(driver);
//		actions.scrollToElement(careers).click(careers).build().perform();
//		driver.navigate().back();
		actions.scrollByAmount(0,1000).perform();
		Thread.sleep(2000);
		actions.scrollByAmount(0,-300).perform();
		
	}
}
