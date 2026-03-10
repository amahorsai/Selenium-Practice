package Popups;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildBrowserPopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.guru99.com/popup.php");
		Thread.sleep(1000);
		driver.findElement(By.linkText("Click Here")).click();
		Thread.sleep(1000);
		String MainWindowId = driver.getWindowHandle();//getting id of main page 
		System.out.println(MainWindowId);
		
		Set<String> AllWindowId = driver.getWindowHandles();//getting id of child page 
		System.out.println(AllWindowId);
		Iterator<String> it = AllWindowId.iterator();
		String MainWindowId1=it.next();
		String childWindowId = it.next();
		
		driver.switchTo().window(childWindowId);//switch to focus on main page to child page 
		Thread.sleep(1000);
		driver.findElement(By.name("emailid")).sendKeys("abc@gmail.com");
		Thread.sleep(3000);
		driver.quit();
		
		
		
	}

}
