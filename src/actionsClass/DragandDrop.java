package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement source = driver.findElement(By.xpath("//a[text()=' 5000 ']"));
		WebElement target = driver.findElement(By.id("amt8"));
		
		Actions actions = new Actions(driver);
//		actions.dragAndDrop(source, target).perform();
//		Thread.sleep(2000);
		actions.clickAndHold(source).moveToElement(target).release().perform();
		Thread.sleep(2000);
	}

}
