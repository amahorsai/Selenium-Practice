package javaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//ScrollBy Amount
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,200)");
//		Thread.sleep(1000);
//		js.executeScript("window.scrollBy(0,200)");
//		Thread.sleep(1000);
//		js.executeScript("window.scrollBy(0,-300)");
		
		//scrollInto View
		
//		WebElement scrollElements = driver.findElement(By.xpath("//a[text()='Already have an account?']"));
//		JavascriptExecutor js1 = (JavascriptExecutor)driver;
//		js1.executeScript("arguments[0].scrollIntoView(true)",scrollElements);
		
		//SendKeys using javascriptExecutor
		
//		WebElement firstNameText = driver.findElement(By.name("firstname"));
//		JavascriptExecutor js2 = (JavascriptExecutor)driver;
//		js2.executeScript("arguments[0].value='ajay'",firstNameText);
		
		//Click using javascriptExecutor
		
		WebElement clickElement = driver.findElement(By.xpath("//a[text()='Already have an account?']"));
		JavascriptExecutor js3 = (JavascriptExecutor)driver;
		js3.executeScript("arguments[0].click()",clickElement);
		
	}

}
