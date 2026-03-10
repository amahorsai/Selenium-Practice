package Popups;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildBrowserpopups {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		String mainWindowId = driver.getWindowHandle();// getting id of main page
		System.out.println(mainWindowId);
		Set<String> allWindowId = driver.getWindowHandles();// getting id of all page
		System.out.println(allWindowId);

		ArrayList<String> al = new ArrayList<String>(allWindowId);
		driver.switchTo().window(al.get(0));
		Thread.sleep(1000);
		driver.switchTo().window(al.get(1));
		driver.findElement(By.name("emailid")).sendKeys("abc@gmail.com");
		Thread.sleep(3000);
	    driver.findElement(By.name("btnLogin")).click();
	    Thread.sleep(3000);
        driver.quit();
		
	}

}
