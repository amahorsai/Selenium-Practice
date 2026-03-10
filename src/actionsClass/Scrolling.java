package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement utilitiesField = driver.findElement(By.xpath("//h3[text()='Utilities']"));
		Actions actions=new Actions(driver);
		//actions.scrollToElement(utilitiesField).perform();
		actions.scrollByAmount(0,900).perform();
		Thread.sleep(2000);
		actions.scrollByAmount(0,-700).perform();
		
	
		
	}

}
