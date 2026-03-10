package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		driver.findElement(By.name("mytext1")).sendKeys("ajay");
		driver.switchTo().defaultContent();	
		driver.switchTo().frame(1);
		driver.findElement(By.name("mytext2")).sendKeys("mahor");
		
		
		
		
	}

}
