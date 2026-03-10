package actionsClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_DropEg1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		WebElement source = driver.findElement(By.xpath("//a[text()=' 5000 ']"));
		WebElement target = driver.findElement(By.id("amt8"));
		Thread.sleep(2000);

		Actions actions = new Actions(driver);// Creat Object of Actions class.

		// actions.dragAndDrop(source, target).perform();
		actions.clickAndHold(source).moveToElement(target).release().build().perform();

		WebElement source1 = driver.findElement(By.xpath("//a[text()=' 5000']"));
		WebElement target1 = driver.findElement(By.id("amt7"));
		Thread.sleep(2000);
		// actions.dragAndDrop(source1, target1).perform();
		actions.clickAndHold(source1).moveToElement(target1).release().build().perform();

		WebElement source2 = driver.findElement(By.xpath("//a[text()=' BANK ']"));
		WebElement target2 = driver.findElement(By.id("bank"));
		Thread.sleep(2000);
		// actions.dragAndDrop(source2, target2).perform();
		actions.clickAndHold(source2).moveToElement(target2).release().build().perform();

		WebElement source3 = driver.findElement(By.xpath("//a[text()=' SALES ']"));
		WebElement target3 = driver.findElement(By.id("loan"));
		Thread.sleep(2000);
		// actions.dragAndDrop(source3, target3).perform();
		actions.clickAndHold(source3).moveToElement(target3).release().build().perform();

		Thread.sleep(5000);
		//Extra activities in this page ====gettext.
		WebElement text = driver.findElement(By.xpath("//h1[text()='Selenium Drag and Drop Example:']"));
		System.out.println("My page text is "+text.getText());

		driver.navigate().refresh();
		driver.quit();

	}

}
