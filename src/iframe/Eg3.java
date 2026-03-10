package iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eg3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe_height_width");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		String text = driver.findElement(By.xpath("//span[text()='\"demo_iframe.htm\"']")).getText();
		System.out.println(text);
		
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[@title='Change Theme']")).click();
	   
	
		
		
		
	}

}
