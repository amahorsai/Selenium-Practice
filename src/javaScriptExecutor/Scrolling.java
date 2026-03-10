package javaScriptExecutor;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//ScrollBy Amount
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,900);");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,900);");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-1200)");
		
		
		
		
	}

}
