package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://vctcpune.com/");
		driver.manage().window().maximize();
		
		WebElement courseOption = driver.findElement(By.xpath("(//a[text()='Courses'])[1]"));
		Actions actions = new Actions(driver);
		Thread.sleep(2000);
		actions.moveToElement(courseOption).perform();
		
	} 

}
